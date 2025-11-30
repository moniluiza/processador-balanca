package com.processador_pesagem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transport_transaction")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransportTransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "truckPlate", referencedColumnName = "plate", nullable = false)
    private TruckEntity truckEntity;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "branchId", referencedColumnName = "id", nullable = false)
    private BranchEntity branchEntity;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "scaleId", referencedColumnName = "id")
    private ScaleEntity scaleEntity;

    @Column(name = "dock", nullable = false)
    private Long dock;

    @Column(name = "gross_weight", precision = 15, scale = 3)
    private BigDecimal grossWeight;

    @Column(name = "net_weight", precision = 15, scale = 3)
    private BigDecimal netWeight;

    @Column(name = "date_weighing")
    private LocalDateTime dataWeighing;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime start;

    @Column(name = "end_time")
    private LocalDateTime end;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "grainId", referencedColumnName = "id")
    private GrainEntity grainEntity;

    @Column(name = "tare", precision = 15, scale = 3)
    private BigDecimal tare;

    @Column(name = "purchase_cost", precision = 15, scale = 2)
    private BigDecimal purchaseCost;

    @Column(name = "profit_percentage", precision = 15, scale = 2)
    private Integer profitPercentage;

    @Column(name = "sell_cost", precision = 15, scale = 2)
    private BigDecimal sellCost;
}
