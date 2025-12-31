package com.wallet.dto;

import java.util.UUID;

public class WalletResponse {
	 private String walletId;
	    private long balance;

	    public WalletResponse(String walletId, long balance) {
	        this.walletId = walletId;
	        this.balance = balance;
	    }

	    public String getWalletId() {
	        return walletId;
	    }

	    public long getBalance() {
	        return balance;
	    }
}