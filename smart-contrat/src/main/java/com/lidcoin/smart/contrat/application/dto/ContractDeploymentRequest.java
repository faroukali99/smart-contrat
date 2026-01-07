package com.lidcoin.smart.contrat.application.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;

// ContractDeploymentRequest.java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractDeploymentRequest {
    @NotNull(message = "L'ID du contrat est obligatoire")
    private Long contractId;

    @NotNull(message = "L'ID du déployeur est obligatoire")
    private Long deployerId;

    private BigDecimal gasLimit;
    private BigDecimal gasPrice;
    private Map<String, Object> constructorParams;
}
