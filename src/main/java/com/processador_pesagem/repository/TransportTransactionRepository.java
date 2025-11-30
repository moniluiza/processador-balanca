package com.processador_pesagem.repository;

import com.processador_pesagem.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransportTransactionRepository extends JpaRepository<TransportTransactionEntity, Long> {

    List<TransportTransactionEntity> findByTruckEntityPlateAndScaleEntityId(String truckPlate, String scaleId);
    List<TransportTransactionEntity> findByBranchEntityId(Long branchId);
    List<TransportTransactionEntity> findByTruckEntityPlate(String truckPlate);
    List<TransportTransactionEntity> findByGrainEntityId(Long grainId);
    List<TransportTransactionEntity> findByStartAndEnd(LocalDateTime start, LocalDateTime end);

    @Query("""
           SELECT t.grainEntity
           FROM TransportTransactionEntity t
           GROUP BY t.grainEntity
           ORDER BY COUNT(t) DESC
           """)
    List<GrainEntity> findGrainsOrderByOccurrencesDesc();

}
