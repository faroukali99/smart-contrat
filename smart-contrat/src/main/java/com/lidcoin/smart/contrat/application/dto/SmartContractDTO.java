package com.lidcoin.smart.contrat.application.dto;

import com.lidcoin.smart.contrat.domain.enums.ContractStatus;
import com.lidcoin.smart.contrat.domain.enums.ContractType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SmartContractDTO {
    private Long id;

    @NotBlank(message = "Le nom du contrat est obligatoire")
    private String contractName;

    private String contractAddress;

    @NotNull(message = "Le type de contrat est obligatoire")
    private ContractType contractType;

    private ContractStatus status;

    @NotNull(message = "L'ID du créateur est obligatoire")
    private Long creatorId;

    private Long ownerId;
    private String bytecode;
    private String abi;
    private String sourceCode;
    private String version;
    private String description;
    private LocalDateTime createdDate;
    private LocalDateTime deployedDate;
    private LocalDateTime lastExecutedDate;
    private Long executionCount;
    private BigDecimal gasLimit;
    private BigDecimal gasPrice;
    private BigDecimal balance;
    private Boolean isVerified;
    private LocalDateTime verificationDate;
    private String compilerVersion;
    private Boolean optimizationEnabled;
    private String transactionHash;
    private Long blockNumber;

    // Constructeurs
    public SmartContractDTO() {}

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContractName() {
        return contractName;
    }

    public void setContractName(String contractName) {
        this.contractName = contractName;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }

    public ContractType getContractType() {
        return contractType;
    }

    public void setContractType(ContractType contractType) {
        this.contractType = contractType;
    }

    public ContractStatus getStatus() {
        return status;
    }

    public void setStatus(ContractStatus status) {
        this.status = status;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public String getBytecode() {
        return bytecode;
    }

    public void setBytecode(String bytecode) {
        this.bytecode = bytecode;
    }

    public String getAbi() {
        return abi;
    }

    public void setAbi(String abi) {
        this.abi = abi;
    }

    public String getSourceCode() {
        return sourceCode;
    }

    public void setSourceCode(String sourceCode) {
        this.sourceCode = sourceCode;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getDeployedDate() {
        return deployedDate;
    }

    public void setDeployedDate(LocalDateTime deployedDate) {
        this.deployedDate = deployedDate;
    }

    public LocalDateTime getLastExecutedDate() {
        return lastExecutedDate;
    }

    public void setLastExecutedDate(LocalDateTime lastExecutedDate) {
        this.lastExecutedDate = lastExecutedDate;
    }

    public Long getExecutionCount() {
        return executionCount;
    }

    public void setExecutionCount(Long executionCount) {
        this.executionCount = executionCount;
    }

    public BigDecimal getGasLimit() {
        return gasLimit;
    }

    public void setGasLimit(BigDecimal gasLimit) {
        this.gasLimit = gasLimit;
    }

    public BigDecimal getGasPrice() {
        return gasPrice;
    }

    public void setGasPrice(BigDecimal gasPrice) {
        this.gasPrice = gasPrice;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Boolean getIsVerified() {
        return isVerified;
    }

    public void setIsVerified(Boolean isVerified) {
        this.isVerified = isVerified;
    }

    public LocalDateTime getVerificationDate() {
        return verificationDate;
    }

    public void setVerificationDate(LocalDateTime verificationDate) {
        this.verificationDate = verificationDate;
    }

    public String getCompilerVersion() {
        return compilerVersion;
    }

    public void setCompilerVersion(String compilerVersion) {
        this.compilerVersion = compilerVersion;
    }

    public Boolean getOptimizationEnabled() {
        return optimizationEnabled;
    }

    public void setOptimizationEnabled(Boolean optimizationEnabled) {
        this.optimizationEnabled = optimizationEnabled;
    }

    public String getTransactionHash() {
        return transactionHash;
    }

    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash;
    }

    public Long getBlockNumber() {
        return blockNumber;
    }

    public void setBlockNumber(Long blockNumber) {
        this.blockNumber = blockNumber;
    }
}