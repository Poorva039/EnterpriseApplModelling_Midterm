package com.spring.poorvapatel.web.flux.service;

import org.springframework.stereotype.Service;

import com.spring.poorvapatel.web.flux.model.Account;
import com.spring.poorvapatel.web.flux.repository.AccountRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Mono<Account> addAccount(Account account) {
        return accountRepository.save(account);
    }

    public Flux<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Mono<Account> getAccountById(String id) {
        return accountRepository.findById(id);
    }
}