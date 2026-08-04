package com.payflow.merchant_service.repository;

import com.payflow.merchant_service.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MerchantRepository extends JpaRepository<Merchant, String> {

    Optional<Merchant> findByEmail(String email);

    Optional<Merchant> findByApiKey(String apiKey);

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);

}