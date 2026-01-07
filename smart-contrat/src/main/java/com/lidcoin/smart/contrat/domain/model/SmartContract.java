package com.lidcoin.smart.contrat.domain.model;

import com.lidcoin.smart.contrat.domain.enums.ContractStatus;
import com.lidcoin.smart.contrat.domain.enums.ContractType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "smart_contracts")
public class SmartContract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom du contrat est obligatoire")
    @Column(name = "contract_name", nullable = false, length = 255)
    private String contractName;

    @Column(name = "contract_address", unique = true, length = 100)
    private String contractAddress; // Généré lors du déploiement

    @Enumerated(EnumType.STRING)
    @Column(name = "contract_type", nullable = false)
    private ContractType contractType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ContractStatus status = ContractStatus.DRAFT;

    @NotNull(message = "L'ID du créateur est obligatoire")
    @Column(name = "creator_id", nullable = false)
    private Long creatorId;

    @Column(name = "owner_id")
    private Long ownerId;

    @Column(name = "bytecode", columnDefinition = "TEXT")
    private String bytecode;

    @Column(name = "abi", columnDefinition = "TEXT")
    private String abi;

    @Column(name = "source_code", columnDefinition = "TEXT")
    private String sourceCode;

    @Column(name = "version", length = 50)
    private String version;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate = LocalDateTime.now();

    @Column(name = "deployed_date")
    private LocalDateTime deployedDate;

    @Column(name = "last_executed_date")
    private LocalDateTime lastExecutedDate;

    @Column(name = "execution_count")
    private Long executionCount = 0L;

    @Column(name = "gas_limit")
    private BigDecimal gasLimit;

    @Column(name = "gas_price")
    private BigDecimal gasPrice;

    @Column(name = "balance")
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(name = "is_verified")
    private Boolean isVerified = false;

    @Column(name = "verification_date")
    private LocalDateTime verificationDate;

    @Column(name = "compiler_version", length = 50)
    private String compilerVersion;

    @Column(name = "optimization_enabled")
    private Boolean optimizationEnabled = false;

    @Column(name = "transaction_hash", length = 100)
    private String transactionHash;

    @Column(name = "block_number")
    private Long blockNumber;

    // Constructeurs
    public SmartContract() {}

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

    // Méthodes utilitaires
    public void incrementExecutionCount() {
        this.executionCount++;
        this.lastExecutedDate = LocalDateTime.now();
    }

    public void updateBalance(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }

    public void deploy(String txHash, Long blockNum) {
        this.status = ContractStatus.DEPLOYED;
        this.deployedDate = LocalDateTime.now();
        this.transactionHash = txHash;
        this.blockNumber = blockNum;
    }

    public void verify() {
        this.isVerified = true;
        this.verificationDate = LocalDateTime.now();
    }

    public boolean isExecutable() {
        return this.status == ContractStatus.DEPLOYED || this.status == ContractStatus.ACTIVE;
    }
}