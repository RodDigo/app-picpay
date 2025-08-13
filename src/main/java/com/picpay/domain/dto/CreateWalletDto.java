package com.picpay.domain.dto;

import com.picpay.domain.entity.Wallet;
import com.picpay.domain.entity.WalletType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateWalletDto(
		@NotBlank String fullname, 
		@NotBlank String cpfCnpj, 
		@NotBlank String email,
		@NotBlank String password, 
		@NotNull WalletType.Enum type) {

	public Wallet toWallet() {
		return new Wallet(fullname, cpfCnpj, email, password, type.get());
	}

}
