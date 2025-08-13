package com.picpay.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.picpay.domain.dto.CreateWalletDto;
import com.picpay.domain.entity.Wallet;
import com.picpay.exception.WalletDataAlreadyExistsException;
import com.picpay.repository.WalletRepository;

@Service
public class WalletService {

	private final WalletRepository repository;
	
	public WalletService(WalletRepository repository) {
		this.repository = repository;
	}

	public Wallet create(CreateWalletDto dto) {
		
		var object = repository.findByCpfCnpjOrEmail(dto.cpfCnpj(), dto.email());
		
		if(object.isPresent()) {
			throw new WalletDataAlreadyExistsException("CpfCnpj Or Email already exists.");
		}
		
		return repository.save(Wallet.builder()
				.fullname(dto.fullname())
				.cpfCnpj(dto.cpfCnpj())
				.email(dto.email())
				.password(dto.password())
				.balance(BigDecimal.ZERO)
				.walletType(dto.type().get())
				.build());
	}
	
	
}
