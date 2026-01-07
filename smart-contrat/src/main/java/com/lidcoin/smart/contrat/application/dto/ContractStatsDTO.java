package com.lidcoin.smart.contrat.application.dto;

import com.lidcoin.smart.contrat.domain.enums.ContractStatus;
import com.lidcoin.smart.contrat.domain.enums.ContractType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;

// ContractStatsDTO.java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractStatsDTO {
    private Long totalContracts;
    private Long activeContracts;
    private Long deployedContracts;
    private Long verifiedContracts;
    private BigDecimal totalValue;
    private Long totalExecutions;
    private Map<ContractType, Long> contractsByType;
    private Map<ContractStatus, Long> contractsByStatus;
}
