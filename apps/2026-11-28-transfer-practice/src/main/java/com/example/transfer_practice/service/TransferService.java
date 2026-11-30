package com.example.transfer_practice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.transfer_practice.dto.TransferResponseDto;
import com.example.transfer_practice.entity.Transfer;
import com.example.transfer_practice.exception.TransferNotFoundException;
import com.example.transfer_practice.repository.TransferRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TransferService {

    private final TransferRepository transferRepository;

    public TransferResponseDto getTransfer(Long id) {
        Transfer transfer = transferRepository.findBy(id)
                .orElseThrow(() -> new TransferNotFoundException("指定された送金履歴が見つかりませんでした"));
        return TransferResponseDto.from(transfer);
    }
}
