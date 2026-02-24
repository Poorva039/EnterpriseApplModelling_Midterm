package com.spring.poorvapatel.web.flux.controller;

import org.springframework.web.bind.annotation.*;

import com.spring.poorvapatel.web.flux.model.Savings;
import com.spring.poorvapatel.web.flux.service.SavingsService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/savings")
public class SavingsController {

    private final SavingsService savingsService;

    public SavingsController(SavingsService savingsService) {
        this.savingsService = savingsService;
    }

    @PostMapping
    public Mono<Savings> createSavings(@RequestBody Savings savings) {
        return savingsService.addSavings(savings);
    }

    @GetMapping
    public Flux<Savings> fetchAllSavings() {
        return savingsService.getAllSavings();
    }

    @GetMapping("/{id}")
    public Mono<Savings> fetchSavingsById(@PathVariable String id) {
        return savingsService.getSavingsById(id);
    }
}