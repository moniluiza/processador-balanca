package com.processador_pesagem.repository;

import com.processador_pesagem.model.GrainEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrainRepository extends JpaRepository<GrainEntity, Long> {
}
