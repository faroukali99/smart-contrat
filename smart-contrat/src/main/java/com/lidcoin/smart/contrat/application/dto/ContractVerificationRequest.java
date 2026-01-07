package com.lidcoin.smart.contrat.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ContractVerificationRequest.java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractVerificationRequest {
    @NotBlank(message = "L'adresse du contrat est obligatoire")
    private String contractAddress;

    @NotBlank(message = "Le code source est obligatoire")
    private String sourceCode;

    @NotBlank(message = "La version du compilateur est obligatoire")
    private String compilerVersion;

    private Boolean optimizationEnabled;
}
