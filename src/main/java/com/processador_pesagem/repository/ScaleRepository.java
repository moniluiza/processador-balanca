package com.processador_pesagem.repository;

import com.processador_pesagem.model.ScaleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScaleRepository extends JpaRepository<ScaleEntity, String> {
}
