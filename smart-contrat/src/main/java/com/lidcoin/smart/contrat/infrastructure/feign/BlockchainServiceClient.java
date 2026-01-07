package com.lidcoin.smart.contrat.infrastructure.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

// BlockchainServiceClient.java
@FeignClient(name = "blockchain-service", url = "${blockchain-service.url:http://localhost:8082}")
public interface BlockchainServiceClient {

    @PostMapping("/api/blockchain/deploy")
    Map<String, Object> deployContract(@RequestBody Map<String, Object> deploymentData);

    @PostMapping("/api/blockchain/execute")
    Map<String, Object> executeTransaction(@RequestBody Map<String, Object> executionData);

    @GetMapping("/api/blockchain/transaction/{txHash}")
    Map<String, Object> getTransaction(@PathVariable("txHash") String txHash);

    @GetMapping("/api/blockchain/block/current")
    Map<String, Object> getCurrentBlock();
}
