package com.picpay.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.picpay.domain.dto.CreateWalletDto;
import com.picpay.domain.entity.Wallet;
import com.picpay.service.WalletService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "/api/wallet", produces = { MediaType.APPLICATION_JSON_VALUE })
public class WalletController {

	private final WalletService walletService;

	public WalletController(WalletService walletService) {
		this.walletService = walletService;
	}
	
	@PostMapping("/create")
	public ResponseEntity<Wallet> create(@RequestBody @Valid CreateWalletDto dto) {
		return ResponseEntity.ok(walletService.create(dto));
	}
}
