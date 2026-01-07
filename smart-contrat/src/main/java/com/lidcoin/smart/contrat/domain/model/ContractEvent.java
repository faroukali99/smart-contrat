package com.lidcoin.smart.contrat.domain.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractEvent {
    private String eventName;
    private LocalDateTime timestamp;
    private String data;
    private String transactionHash;
}
