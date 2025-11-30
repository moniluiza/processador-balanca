package com.processador_pesagem.service;

import com.processador_pesagem.exception.MissingAttributeException;
import com.processador_pesagem.model.*;
import com.processador_pesagem.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RegistryService {

    private final TransportTransactionRepository repository;
    private final ScaleRepository scaleRepository;
    private final TruckRepository truckRepository;
    private final BranchRepository branchRepository;
    private final GrainRepository grainRepository;

    public TransportTransactionEntity saveTransaction(TransationRequest request) throws MissingAttributeException {
        Optional<TruckEntity> truckEntity = truckRepository.findById(request.getPlate());
        Optional<BranchEntity> branchEntity = branchRepository.findById(request.getBranchId());
        Optional<GrainEntity> grainEntity = grainRepository.findById(request.getGrainId());
        if (truckEntity.isEmpty() || branchEntity.isEmpty() || grainEntity.isEmpty()) {
            throw new MissingAttributeException("truck, branch or grain");
        }

        TransportTransactionEntity obj = TransportTransactionEntity.builder().start(LocalDateTime.now())
                .truckEntity(truckEntity.get())
                .branchEntity(branchEntity.get())
                .grainEntity(grainEntity.get())
                .tare(request.getTare())
                .purchaseCost(request.getCost())
                .dock(request.getDock())
                .build();
        return repository.save(obj);
    }

    public TransportTransactionEntity getTransaction(String id) {
        Optional<TransportTransactionEntity> transportTransactionEntity = repository.findById(Long.valueOf(id));
        return transportTransactionEntity.orElse(null);
    }

    public ScaleEntity saveScale(String id) {
        return scaleRepository.save(ScaleEntity.builder().id(id).build());
    }

    public TruckEntity saveTruck(String plate) {
        return truckRepository.save(TruckEntity.builder().plate(plate).build());
    }

    public BranchEntity saveBranch(String name) {
        return branchRepository.save(BranchEntity.builder().name(name).build());
    }

    public GrainEntity saveGrain(String name) {
        return grainRepository.save(GrainEntity.builder().name(name).build());
    }
}
