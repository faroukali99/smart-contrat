package com.lidcoin.smart.contrat.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

// ContractExecutionRequest.java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractExecutionRequest {
    @NotBlank(message = "L'adresse du contrat est obligatoire")
    private String contractAddress;

    @NotBlank(message = "Le nom de la fonction est obligatoire")
    private String functionName;

    @NotNull(message = "L'ID de l'exécuteur est obligatoire")
    private Long executorId;

    private List<Object> parameters;
    private BigDecimal value;
    private BigDecimal gasLimit;
}
