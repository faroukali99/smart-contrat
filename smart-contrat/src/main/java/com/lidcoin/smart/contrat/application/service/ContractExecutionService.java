package com.lidcoin.smart.contrat.application.service;

import com.lidcoin.smart.contrat.application.dto.ContractExecutionRequest;
import com.lidcoin.smart.contrat.application.dto.ContractExecutionResponse;
import com.lidcoin.smart.contrat.domain.model.SmartContract;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContractExecutionService {

    private final BlockchainService blockchainService;

    public ContractExecutionResponse execute(SmartContract contract, ContractExecutionRequest request) {
        log.info("Exécution de la fonction {} sur le contrat {}",
                request.getFunctionName(), contract.getContractAddress());

        try {
            // Validation des paramètres
            validateExecutionRequest(request);

            // Estimation du gas
            BigDecimal estimatedGas = estimateGas(contract, request);

            // Exécution de la transaction sur la blockchain
            String txHash = blockchainService.executeTransaction(
                    contract.getContractAddress(),
                    request.getFunctionName(),
                    request.getParameters(),
                    request.getValue()
            );

            // Récupération du résultat
            Object result = blockchainService.getTransactionResult(txHash);

            ContractExecutionResponse response = new ContractExecutionResponse();
            response.setSuccess(true);
            response.setTransactionHash(txHash);
            response.setMessage("Exécution réussie");
            response.setResult(result);
            response.setGasUsed(estimatedGas);
            response.setExecutionTime(LocalDateTime.now());

            log.info("Exécution terminée avec succès: TxHash={}", txHash);
            return response;

        } catch (Exception e) {
            log.error("Erreur lors de l'exécution du contrat", e);

            ContractExecutionResponse response = new ContractExecutionResponse();
            response.setSuccess(false);
            response.setMessage("Erreur: " + e.getMessage());
            response.setExecutionTime(LocalDateTime.now());

            return response;
        }
    }

    private void validateExecutionRequest(ContractExecutionRequest request) {
        if (request.getFunctionName() == null || request.getFunctionName().isEmpty()) {
            throw new IllegalArgumentException("Le nom de la fonction est requis");
        }

        if (request.getExecutorId() == null) {
            throw new IllegalArgumentException("L'ID de l'exécuteur est requis");
        }
    }

    private BigDecimal estimateGas(SmartContract contract, ContractExecutionRequest request) {
        // Simulation de l'estimation du gas
        BigDecimal baseGas = new BigDecimal("21000");
        BigDecimal paramGas = request.getParameters() != null ?
                new BigDecimal(request.getParameters().size() * 1000) : BigDecimal.ZERO;

        return baseGas.add(paramGas);
    }
}

