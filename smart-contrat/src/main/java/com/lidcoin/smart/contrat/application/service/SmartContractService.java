package com.lidcoin.smart.contrat.application.service;

import com.lidcoin.smart.contrat.application.dto.*;
import com.lidcoin.smart.contrat.domain.enums.ContractStatus;
import com.lidcoin.smart.contrat.domain.enums.ContractType;
import com.lidcoin.smart.contrat.domain.model.SmartContract;
import com.lidcoin.smart.contrat.infrastructure.repository.SmartContractRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class SmartContractService {

    private final SmartContractRepository contractRepository;
    private final ContractExecutionService executionService;
    private final BlockchainService blockchainService;

    public SmartContractDTO createContract(SmartContractDTO dto) {
        log.info("Création d'un nouveau contrat: {}", dto.getContractName());

        SmartContract contract = new SmartContract();
        contract.setContractName(dto.getContractName());
        contract.setContractType(dto.getContractType());
        contract.setCreatorId(dto.getCreatorId());
        contract.setOwnerId(dto.getOwnerId() != null ? dto.getOwnerId() : dto.getCreatorId());
        contract.setSourceCode(dto.getSourceCode());
        contract.setDescription(dto.getDescription());
        contract.setVersion(dto.getVersion());
        contract.setGasLimit(dto.getGasLimit());
        contract.setGasPrice(dto.getGasPrice());
        contract.setStatus(ContractStatus.DRAFT);

        SmartContract saved = contractRepository.save(contract);
        log.info("Contrat créé avec succès: ID={}", saved.getId());

        return mapToDTO(saved);
    }

    public SmartContractDTO deployContract(ContractDeploymentRequest request) {
        log.info("Déploiement du contrat ID: {}", request.getContractId());

        SmartContract contract = contractRepository.findById(request.getContractId())
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));

        if (contract.getStatus() != ContractStatus.DRAFT &&
                contract.getStatus() != ContractStatus.PENDING_DEPLOYMENT) {
            throw new RuntimeException("Le contrat ne peut pas être déployé dans cet état: " + contract.getStatus());
        }

        contract.setStatus(ContractStatus.DEPLOYING);
        contractRepository.save(contract);

        try {
            // Génération d'une adresse de contrat
            String contractAddress = generateContractAddress();

            // Simulation du déploiement sur la blockchain
            String txHash = blockchainService.deployContract(contract, request);
            Long blockNumber = blockchainService.getCurrentBlockNumber();

            contract.setContractAddress(contractAddress);
            contract.deploy(txHash, blockNumber);

            SmartContract deployed = contractRepository.save(contract);
            log.info("Contrat déployé avec succès: Adresse={}", contractAddress);

            return mapToDTO(deployed);
        } catch (Exception e) {
            log.error("Échec du déploiement du contrat", e);
            contract.setStatus(ContractStatus.FAILED);
            contractRepository.save(contract);
            throw new RuntimeException("Échec du déploiement: " + e.getMessage());
        }
    }

    public ContractExecutionResponse executeContract(ContractExecutionRequest request) {
        log.info("Exécution du contrat: {}", request.getContractAddress());

        SmartContract contract = contractRepository.findByContractAddress(request.getContractAddress())
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));

        if (!contract.isExecutable()) {
            throw new RuntimeException("Le contrat n'est pas exécutable: " + contract.getStatus());
        }

        try {
            ContractExecutionResponse response = executionService.execute(contract, request);

            contract.incrementExecutionCount();
            contractRepository.save(contract);

            log.info("Contrat exécuté avec succès: TxHash={}", response.getTransactionHash());
            return response;
        } catch (Exception e) {
            log.error("Échec de l'exécution du contrat", e);
            throw new RuntimeException("Échec de l'exécution: " + e.getMessage());
        }
    }

    public SmartContractDTO verifyContract(ContractVerificationRequest request) {
        log.info("Vérification du contrat: {}", request.getContractAddress());

        SmartContract contract = contractRepository.findByContractAddress(request.getContractAddress())
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));

        // Vérification du code source
        boolean verified = verifySourceCode(contract, request);

        if (verified) {
            contract.verify();
            contract.setCompilerVersion(request.getCompilerVersion());
            contract.setOptimizationEnabled(request.getOptimizationEnabled());
            contractRepository.save(contract);
            log.info("Contrat vérifié avec succès");
        } else {
            throw new RuntimeException("La vérification du contrat a échoué");
        }

        return mapToDTO(contract);
    }

    public SmartContractDTO pauseContract(String contractAddress) {
        SmartContract contract = contractRepository.findByContractAddress(contractAddress)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));

        if (!contract.getStatus().canPause()) {
            throw new RuntimeException("Le contrat ne peut pas être mis en pause");
        }

        contract.setStatus(ContractStatus.PAUSED);
        return mapToDTO(contractRepository.save(contract));
    }

    public SmartContractDTO resumeContract(String contractAddress) {
        SmartContract contract = contractRepository.findByContractAddress(contractAddress)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));

        if (!contract.getStatus().canResume()) {
            throw new RuntimeException("Le contrat ne peut pas être réactivé");
        }

        contract.setStatus(ContractStatus.ACTIVE);
        return mapToDTO(contractRepository.save(contract));
    }

    public SmartContractDTO getContract(Long id) {
        SmartContract contract = contractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));
        return mapToDTO(contract);
    }

    public SmartContractDTO getContractByAddress(String address) {
        SmartContract contract = contractRepository.findByContractAddress(address)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));
        return mapToDTO(contract);
    }

    public List<SmartContractDTO> getUserContracts(Long userId) {
        return contractRepository.findByUserId(userId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<SmartContractDTO> getContractsByType(ContractType type) {
        return contractRepository.findByContractType(type).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<SmartContractDTO> getContractsByStatus(ContractStatus status) {
        return contractRepository.findByStatus(status).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ContractStatsDTO getContractStats() {
        List<SmartContract> allContracts = contractRepository.findAll();

        ContractStatsDTO stats = new ContractStatsDTO();
        stats.setTotalContracts((long) allContracts.size());
        stats.setActiveContracts(contractRepository.countByStatus(ContractStatus.ACTIVE));
        stats.setDeployedContracts(contractRepository.countByStatus(ContractStatus.DEPLOYED));
        stats.setVerifiedContracts((long) contractRepository.findByIsVerified(true).size());

        stats.setTotalValue(allContracts.stream()
                .map(SmartContract::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add));

        stats.setTotalExecutions(allContracts.stream()
                .mapToLong(SmartContract::getExecutionCount)
                .sum());

        return stats;
    }

    private String generateContractAddress() {
        return "0x" + UUID.randomUUID().toString().replace("-", "").substring(0, 40);
    }

    private boolean verifySourceCode(SmartContract contract, ContractVerificationRequest request) {
        // Simulation de la vérification
        return request.getSourceCode() != null && !request.getSourceCode().isEmpty();
    }

    private SmartContractDTO mapToDTO(SmartContract contract) {
        SmartContractDTO dto = new SmartContractDTO();
        dto.setId(contract.getId());
        dto.setContractName(contract.getContractName());
        dto.setContractAddress(contract.getContractAddress());
        dto.setContractType(contract.getContractType());
        dto.setStatus(contract.getStatus());
        dto.setCreatorId(contract.getCreatorId());
        dto.setOwnerId(contract.getOwnerId());
        dto.setBytecode(contract.getBytecode());
        dto.setAbi(contract.getAbi());
        dto.setSourceCode(contract.getSourceCode());
        dto.setVersion(contract.getVersion());
        dto.setDescription(contract.getDescription());
        dto.setCreatedDate(contract.getCreatedDate());
        dto.setDeployedDate(contract.getDeployedDate());
        dto.setLastExecutedDate(contract.getLastExecutedDate());
        dto.setExecutionCount(contract.getExecutionCount());
        dto.setGasLimit(contract.getGasLimit());
        dto.setGasPrice(contract.getGasPrice());
        dto.setBalance(contract.getBalance());
        dto.setIsVerified(contract.getIsVerified());
        dto.setVerificationDate(contract.getVerificationDate());
        dto.setCompilerVersion(contract.getCompilerVersion());
        dto.setOptimizationEnabled(contract.getOptimizationEnabled());
        dto.setTransactionHash(contract.getTransactionHash());
        dto.setBlockNumber(contract.getBlockNumber());
        return dto;
    }
}