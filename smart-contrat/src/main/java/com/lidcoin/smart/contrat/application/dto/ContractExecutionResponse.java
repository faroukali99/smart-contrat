package com.lidcoin.smart.contrat.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// ContractExecutionResponse.java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractExecutionResponse {
    private boolean success;
    private String transactionHash;
    private String message;
    private Object result;
    private BigDecimal gasUsed;
    private LocalDateTime executionTime;
}
