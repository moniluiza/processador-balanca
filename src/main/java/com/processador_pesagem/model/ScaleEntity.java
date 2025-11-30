package com.processador_pesagem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "scale")
@Builder
@AllArgsConstructor
@Data
@NoArgsConstructor
public class ScaleEntity {

    @Id
    private String id;
}
