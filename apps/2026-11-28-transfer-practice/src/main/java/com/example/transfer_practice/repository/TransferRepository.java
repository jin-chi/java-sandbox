package com.example.transfer_practice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.transfer_practice.entity.Transfer;

public interface TransferRepository extends JpaRepository<Transfer, Long> {

    @EntityGraph(attributePaths = {"fromAccount", "toAccount"})
    Optional<Transfer> findBy(Long id);
}
