package com.spring.poorvapatel.web.flux.service;

import org.springframework.stereotype.Service;

import com.spring.poorvapatel.web.flux.model.Savings;
import com.spring.poorvapatel.web.flux.repository.SavingsRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class SavingsService {

    private final SavingsRepository savingsRepository;

    public SavingsService(SavingsRepository savingsRepository) {
        this.savingsRepository = savingsRepository;
    }

    public Mono<Savings> addSavings(Savings savings) {
        return savingsRepository.save(savings);
    }

    public Flux<Savings> getAllSavings() {
        return savingsRepository.findAll();
    }

    public Mono<Savings> getSavingsById(String id) {
        return savingsRepository.findById(id);
    }
}