package com.wallet.exception;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WalletNotFoundException.class)
    public ResponseEntity<Map<String, String>> walletNotFound() {
        return ResponseEntity.status(404)
                .body(Map.of("error", "WALLET_NOT_FOUND"));
    }

    @ExceptionHandler(InsufficientFundsException.class)
    public ResponseEntity<Map<String, String>> insufficientFunds() {
        return ResponseEntity.badRequest()
                .body(Map.of("error", "INSUFFICIENT_FUNDS"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> generic() {
        return ResponseEntity.badRequest()
                .body(Map.of("error", "INVALID_REQUEST"));
    }
}

