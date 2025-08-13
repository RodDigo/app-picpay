package com.picpay.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.picpay.domain.entity.WalletType;

public interface WalletTypeRepository extends JpaRepository<WalletType, Long> {

}
