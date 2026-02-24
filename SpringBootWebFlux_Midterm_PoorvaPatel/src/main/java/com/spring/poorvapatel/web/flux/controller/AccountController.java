package com.spring.poorvapatel.web.flux.controller;

import org.springframework.web.bind.annotation.*;

import com.spring.poorvapatel.web.flux.model.Account;
import com.spring.poorvapatel.web.flux.service.AccountService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public Mono<Account> createAccount(@RequestBody Account account) {
        return accountService.addAccount(account);
    }

    @GetMapping
    public Flux<Account> fetchAllAccounts() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public Mono<Account> fetchAccountById(@PathVariable String id) {
        return accountService.getAccountById(id);
    }
}