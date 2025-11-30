package com.processador_pesagem.service;

import com.processador_pesagem.exception.MissingAttributeException;
import com.processador_pesagem.model.*;
import com.processador_pesagem.repository.ScaleRepository;
import com.processador_pesagem.repository.TransportTransactionRepository;
import com.processador_pesagem.repository.TruckRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
@Slf4j
public class WeighingAggregatorService {

    private static final String KEY_PREFIX = "weighing:";

    private final RedisTemplate<String, WeighingRequest> redisTemplate;
    private final TransportTransactionRepository repository;
    private final ScaleRepository scaleRepository;
    private final TruckRepository truckRepository;

    private String buildKey(WeighingRequest request) {
        return KEY_PREFIX + request.getId() + ":" + request.getPlate() + ":" + request.getWeight().setScale(2, RoundingMode.HALF_UP);
    }

    public void handleReading(WeighingRequest request) throws MissingAttributeException {
        String key = buildKey(request);

        // add item to the end of the list
        Long size = redisTemplate.opsForList().rightPush(key, request);

        // define a TTL
        if (size != null && size == 1L) {
            redisTemplate.expire(key, Duration.ofMinutes(5));
        }

        if (size != null && size == 3L) {
            List<WeighingRequest> readings =
                    redisTemplate.opsForList().range(key, 0, -1);
            redisTemplate.delete(key);
            if (readings != null && !readings.isEmpty()) {
                saveWeighing(request);
            }
        }
    }

    private TransportTransactionEntity setWeightInfo(WeighingRequest request, List<TransportTransactionEntity> obj) {
        TransportTransactionEntity transportTransactionEntity = obj.get(0);
        transportTransactionEntity.setDataWeighing(LocalDateTime.now());
        transportTransactionEntity.setGrossWeight(request.getWeight());
        transportTransactionEntity.setNetWeight(request.getWeight().subtract(transportTransactionEntity.getTare()));
        setCost(transportTransactionEntity);
        return transportTransactionEntity;
    }

    private void saveWeighing(WeighingRequest request) throws MissingAttributeException {
        Optional<ScaleEntity> scaleEntity = scaleRepository.findById(request.getId());
        Optional<TruckEntity> truckEntity = truckRepository.findById(request.getPlate());
        if (scaleEntity.isEmpty() || truckEntity.isEmpty()) {
            throw new MissingAttributeException("scale");
        }

        List<TransportTransactionEntity> obj = repository.findByTruckEntityPlateAndScaleEntityId(truckEntity.get().getPlate(),scaleEntity.get().getId());
        if (obj.isEmpty()) {
            throw new MissingAttributeException("transaction");
        }
        TransportTransactionEntity save = repository.save(setWeightInfo(request, obj));
        log.info(save.getId().toString());
    }

    private void setCost(TransportTransactionEntity transportTransactionEntity) {
        Map<Long, Integer> profitMap = calculateProfit();
        Integer profit = profitMap.get(transportTransactionEntity.getGrainEntity().getId());
        transportTransactionEntity.setProfitPercentage(profit);
        BigDecimal profitFactor = BigDecimal
                .valueOf(profit)
                .movePointLeft(2);
        BigDecimal sellCost = transportTransactionEntity.getPurchaseCost()
                .multiply(BigDecimal.ONE.add(profitFactor));
        transportTransactionEntity.setSellCost(sellCost);
    }

    private Map<Long, Integer> calculateProfit() {
        List<GrainEntity> grainList = repository.findGrainsOrderByOccurrencesDesc();
        int div = 15 / grainList.size();
        Map<Long, Integer> grainMap = new HashMap<>();
        AtomicInteger count = new AtomicInteger(1);
        grainList.forEach(g ->{
            grainMap.put(g.getId(),(div * count.get())+5);
            count.getAndIncrement();
        });
        return grainMap;
    }
}
