package com.processador_pesagem.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WeighingRequest {

    private String id;
    private String plate;
    private BigDecimal weight;
}
