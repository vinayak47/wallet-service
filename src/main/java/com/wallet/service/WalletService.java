package com.wallet.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.wallet.dto.OperationType;
import com.wallet.dto.WalletOperationRequest;
import com.wallet.entity.Wallet;
import com.wallet.exception.InsufficientFundsException;
import com.wallet.exception.WalletNotFoundException;
import com.wallet.repository.WalletRepository;

import jakarta.transaction.Transactional;

@Service
public class WalletService {

	
	private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }
    

    @Transactional
    public void process(WalletOperationRequest request) {

        if (request == null || request.getWalletId() == null) {
            throw new IllegalArgumentException("Invalid request");
        }

        Wallet wallet = walletRepository.findById(request.getWalletId())
                .orElseThrow(()->new WalletNotFoundException("wallet not found"));

        if (request.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (request.getOperationType() == OperationType.WITHDRAW) {

            if (wallet.getBalance() < request.getAmount()) {
                throw new InsufficientFundsException("insuffiencent fund");
            }

            wallet.setBalance(wallet.getBalance() - request.getAmount());

        } else if (request.getOperationType() == OperationType.DEPOSIT) {

            wallet.setBalance(wallet.getBalance() + request.getAmount());
        }

        wallet.setUpdatedAt(LocalDateTime.now());
        walletRepository.save(wallet);
    }

    public Wallet getWallet(String id) {
        return walletRepository.findById(id)
        		.orElseThrow(()->new WalletNotFoundException("wallet not found"));
    }
}
