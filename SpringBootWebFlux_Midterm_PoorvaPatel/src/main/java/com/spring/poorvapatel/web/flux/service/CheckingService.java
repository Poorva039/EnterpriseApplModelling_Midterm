package com.spring.poorvapatel.web.flux.service;

import org.springframework.stereotype.Service;

import com.spring.poorvapatel.web.flux.model.Checking;
import com.spring.poorvapatel.web.flux.repository.CheckingRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CheckingService {

    private final CheckingRepository checkingRepository;

    public CheckingService(CheckingRepository checkingRepository) {
        this.checkingRepository = checkingRepository;
    }

    public Mono<Checking> addChecking(Checking checking) {
        return checkingRepository.save(checking);
    }

    public Flux<Checking> getAllChecking() {
        return checkingRepository.findAll();
    }

    public Mono<Checking> getCheckingById(String id) {
        return checkingRepository.findById(id);
    }
}