package com.processador_pesagem.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransationRequest {
    private Long id;
    private String plate;
    private Long branchId;
    private Long grainId;
    private Long dock;
    private BigDecimal tare;
    private BigDecimal cost;
}
