package com.processador_pesagem.controller;

import com.processador_pesagem.exception.MissingAttributeException;
import com.processador_pesagem.model.*;
import com.processador_pesagem.service.RegistryService;
import com.processador_pesagem.service.ReportService;
import com.processador_pesagem.service.WeighingAggregatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class MainController {

    private final RegistryService service;
    private final WeighingAggregatorService weighingAggregatorService;
    private final ReportService reportService;

    @PostMapping("/execute")
    public void execute(@RequestBody WeighingRequest request) throws MissingAttributeException {
        weighingAggregatorService.handleReading(request);
    }

    @GetMapping("/transactions")
    public TransportTransactionEntity getTransaction(@RequestParam String id) {
        return service.getTransaction(id);
    }

    @PostMapping("/transactions")
    public TransportTransactionEntity saveTransaction(@RequestBody TransationRequest request) throws MissingAttributeException {
        return service.saveTransaction(request);
    }

    @PostMapping("/scales")
    public ScaleEntity saveScale(@RequestBody String id) {
        return service.saveScale(id);
    }

    @PostMapping("/trucks")
    public TruckEntity saveTruck(@RequestBody String plate) {
        return service.saveTruck(plate);
    }

    @PostMapping("/branches")
    public BranchEntity saveBranch(@RequestBody String name) {
        return service.saveBranch(name);
    }

    @PostMapping("/grains")
    public GrainEntity saveGrain(@RequestBody String name) {
        return service.saveGrain(name);
    }

    @GetMapping("/weights")
    public List<BigDecimal> getWeightList(@RequestParam Long branchId, @RequestParam String plate,
                                          @RequestParam Long grainId, @RequestParam String start,
                                          @RequestParam String end) {
        return reportService.getWeightList(branchId,plate,grainId,start,end);
    }

    @GetMapping("/profits")
    public List<Integer> getProfitsList(@RequestParam Long branchId, @RequestParam String plate,
                                          @RequestParam Long grainId, @RequestParam String start,
                                          @RequestParam String end) {
        return reportService.getProfitList(branchId,plate,grainId,start,end);
    }

    @GetMapping("/costs")
    public List<BigDecimal> getSellCostsList(@RequestParam Long branchId, @RequestParam String plate,
                                          @RequestParam Long grainId, @RequestParam String start,
                                          @RequestParam String end) {
        return reportService.getSellCostList(branchId,plate,grainId,start,end);
    }
}
