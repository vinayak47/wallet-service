package com.wallet.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wallet.dto.WalletOperationRequest;
import com.wallet.dto.WalletResponse;
import com.wallet.entity.Wallet;
import com.wallet.service.WalletService;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallet")
    public ResponseEntity<Void> operate(@RequestBody WalletOperationRequest request) {
        walletService.process(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/wallets/{id}")
    public WalletResponse get(@PathVariable String id) {
        Wallet wallet = walletService.getWallet(id);
        return new WalletResponse(wallet.getId(), wallet.getBalance());
    }
}
