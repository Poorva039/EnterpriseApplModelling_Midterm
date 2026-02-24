package com.spring.poorvapatel.web.flux.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.spring.poorvapatel.web.flux.model.Checking;

@Repository
public interface CheckingRepository extends ReactiveMongoRepository<Checking, String> {
}