package com.spring.poorvapatel.web.flux.controller;

import org.springframework.web.bind.annotation.*;

import com.spring.poorvapatel.web.flux.model.Checking;
import com.spring.poorvapatel.web.flux.service.CheckingService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/checking")
public class CheckingController {

    private final CheckingService checkingService;

    public CheckingController(CheckingService checkingService) {
        this.checkingService = checkingService;
    }

    @PostMapping
    public Mono<Checking> createChecking(@RequestBody Checking checking) {
        return checkingService.addChecking(checking);
    }

    @GetMapping
    public Flux<Checking> fetchAllChecking() {
        return checkingService.getAllChecking();
    }

    @GetMapping("/{id}")
    public Mono<Checking> fetchCheckingById(@PathVariable String id) {
        return checkingService.getCheckingById(id);
    }
}