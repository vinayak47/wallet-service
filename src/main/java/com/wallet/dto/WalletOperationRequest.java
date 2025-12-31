package com.wallet.dto;

import java.util.UUID;

public class WalletOperationRequest {

	 private String walletId;
	    private OperationType operationType;
	    private long amount;

	    public String getWalletId() {
	        return walletId;
	    }

	    public void setWalletId(String walletId) {
	        this.walletId = walletId;
	    }

	    public OperationType getOperationType() {
	        return operationType;
	    }

	    public void setOperationType(OperationType operationType) {
	        this.operationType = operationType;
	    }

	    public long getAmount() {
	        return amount;
	    }

	    public void setAmount(long amount) {
	        this.amount = amount;
	    }
}
