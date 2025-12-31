package com.wallet.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "wallet")
public class Wallet {

	@Id
	@Column(length = 36)
	private String id;

	@Column(nullable = false)
	private long balance;

	@Version
	private Long version;

	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
	
	public Wallet() {
		
	}


	public Wallet(String id, long balance, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.balance = balance;
		this.version = version;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public long getBalance() {
		return balance;
	}


	public void setBalance(long balance) {
		this.balance = balance;
	}


	public Long getVersion() {
		return version;
	}


	public void setVersion(Long version) {
		this.version = version;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}


	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	
	
	
	
	
	
	
	
	
	
}
