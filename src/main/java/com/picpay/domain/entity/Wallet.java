package com.picpay.domain.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_wallet")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Wallet {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "full_name", unique  = true)
	private String fullname;
	
	@Column(name = "cpf_cnpj", unique  = true)
	private String cpfCnpj;
	
	private String email;
	
	private String password;
	
	private BigDecimal balance = BigDecimal.ZERO;
	
	@ManyToOne
	@JoinColumn(name = "wallet_type_id")
	private WalletType walletType;

	public Wallet(String fullname, String cpfCnpj, String email, String password, WalletType walletType) {
		this.fullname = fullname;
		this.cpfCnpj = cpfCnpj;
		this.email = email;
		this.password = password;
		this.walletType = walletType;
	}
	
}
