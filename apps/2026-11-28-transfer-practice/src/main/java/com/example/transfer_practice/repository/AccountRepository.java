package com.example.transfer_practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.transfer_practice.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
