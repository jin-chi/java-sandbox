package com.example.transfer_practice.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

import org.springframework.stereotype.Service;

import com.example.transfer_practice.dto.TransferRequestDto;
import com.example.transfer_practice.dto.TransferResponseDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IdempotentTransferService {

    private final TransferService transferService;

    public TransferResponseDto transfer(String idempotencyKey, TransferRequestDto req) {

        String hash = hash(req);

    }

    private String hash(TransferRequestDto req) {
        String source = req.getFromAccountId() + ":" + req.getToAccountId() + ":" + req.getAmount();
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(source.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
