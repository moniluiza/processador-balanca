package com.processador_pesagem.service;

import com.processador_pesagem.exception.MissingAttributeException;
import com.processador_pesagem.model.TransportTransactionEntity;
import com.processador_pesagem.repository.TransportTransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReportService {

    private final TransportTransactionRepository repository;

    public List<BigDecimal> getWeightList(Long branchId, String plate,
                                          Long grainId, String start,
                                          String end) {
        if (branchId != null) {
            return getWeightList(repository.findByBranchEntityId(branchId));
        }
        if (plate != null) {
            return getWeightList(repository.findByTruckEntityPlate(plate));
        }
        if (grainId != null) {
            return getWeightList(repository.findByGrainEntityId(grainId));
        }
        if (start != null && end != null) {
            return getWeightList(repository.findByStartAndEnd(LocalDateTime.parse(start),LocalDateTime.parse(end)));
        }
        return null;
    }

    private List<BigDecimal> getWeightList(List<TransportTransactionEntity> entities) {
        return entities.stream().map(TransportTransactionEntity::getGrossWeight).collect(Collectors.toList());
    }

    public List<Integer> getProfitList(Long branchId, String plate,
                                          Long grainId, String start,
                                          String end) {
        if (branchId != null) {
            return getProfitList(repository.findByBranchEntityId(branchId));
        }
        if (plate != null) {
            return getProfitList(repository.findByTruckEntityPlate(plate));
        }
        if (grainId != null) {
            return getProfitList(repository.findByGrainEntityId(grainId));
        }
        if (start != null && end != null) {
            return getProfitList(repository.findByStartAndEnd(LocalDateTime.parse(start),LocalDateTime.parse(end)));
        }
        return null;
    }

    private List<Integer> getProfitList(List<TransportTransactionEntity> entities) {
        return entities.stream().map(TransportTransactionEntity::getProfitPercentage).collect(Collectors.toList());
    }

    public List<BigDecimal> getSellCostList(Long branchId, String plate,
                                          Long grainId, String start,
                                          String end) {
        if (branchId != null) {
            return getSellCostList(repository.findByBranchEntityId(branchId));
        }
        if (plate != null) {
            return getSellCostList(repository.findByTruckEntityPlate(plate));
        }
        if (grainId != null) {
            return getSellCostList(repository.findByGrainEntityId(grainId));
        }
        if (start != null && end != null) {
            return getSellCostList(repository.findByStartAndEnd(LocalDateTime.parse(start),LocalDateTime.parse(end)));
        }
        return null;
    }

    private List<BigDecimal> getSellCostList(List<TransportTransactionEntity> entities) {
        return entities.stream().map(TransportTransactionEntity::getSellCost).collect(Collectors.toList());
    }

}
