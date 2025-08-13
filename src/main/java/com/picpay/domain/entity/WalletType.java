package com.picpay.domain.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_wallet_type")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WalletType {

	@Id
	private Long id;
	
	private String description;
	
	public enum Enum {
		USER(1L, "user"),
		MERCHANT(2L, "merchant");
		
		Enum(Long id, String description) {
			this.id = id;
			this.description = description;
		}
		
		@Getter
		private Long id;
		@Getter
		private String description;
		
		public WalletType get() {
			return new WalletType(id, description);
		}
	}
}
