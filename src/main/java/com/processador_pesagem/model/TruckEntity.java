package com.processador_pesagem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "truck")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TruckEntity {

    @Id
    private String plate;
}
