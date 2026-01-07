package com.lidcoin.smart.contrat.infrastructure.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

// WalletServiceClient.java
@FeignClient(name = "wallet-service", url = "${wallet-service.url:http://localhost:8083}")
public interface WalletServiceClient {

    @GetMapping("/api/wallets/user/{userId}")
    Map<String, Object> getUserWallet(@PathVariable("userId") Long userId);

    @GetMapping("/api/wallets/address/{address}")
    Map<String, Object> getWalletByAddress(@PathVariable("address") String address);

    @PostMapping("/api/wallets/transfer")
    Map<String, Object> transferFunds(@RequestBody Map<String, Object> transferData);

    @GetMapping("/api/wallets/{address}/balance")
    Map<String, Object> getBalance(@PathVariable("address") String address);
}
