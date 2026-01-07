package com.lidcoin.smart.contrat.application.controller;

import com.lidcoin.smart.contrat.application.dto.*;
import com.lidcoin.smart.contrat.application.service.SmartContractService;
import com.lidcoin.smart.contrat.domain.enums.ContractStatus;
import com.lidcoin.smart.contrat.domain.enums.ContractType;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contracts")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class SmartContractController {

    private final SmartContractService contractService;

    @PostMapping
    public ResponseEntity<?> createContract(@Valid @RequestBody SmartContractDTO dto) {
        try {
            SmartContractDTO created = contractService.createContract(dto);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Contrat créé avec succès");
            response.put("contract", created);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/deploy")
    public ResponseEntity<?> deployContract(@Valid @RequestBody ContractDeploymentRequest request) {
        try {
            SmartContractDTO deployed = contractService.deployContract(request);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Contrat déployé avec succès");
            response.put("contract", deployed);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/execute")
    public ResponseEntity<?> executeContract(@Valid @RequestBody ContractExecutionRequest request) {
        try {
            ContractExecutionResponse result = contractService.executeContract(request);
            if (result.isSuccess()) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("execution", result);
                return ResponseEntity.ok(response);
            } else {
                return buildErrorResponse(result.getMessage(), HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyContract(@Valid @RequestBody ContractVerificationRequest request) {
        try {
            SmartContractDTO verified = contractService.verifyContract(request);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Contrat vérifié avec succès");
            response.put("contract", verified);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getContract(@PathVariable Long id) {
        try {
            SmartContractDTO contract = contractService.getContract(id);
            return ResponseEntity.ok(contract);
        } catch (Exception e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/address/{address}")
    public ResponseEntity<?> getContractByAddress(@PathVariable String address) {
        try {
            SmartContractDTO contract = contractService.getContractByAddress(address);
            return ResponseEntity.ok(contract);
        } catch (Exception e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SmartContractDTO>> getUserContracts(@PathVariable Long userId) {
        List<SmartContractDTO> contracts = contractService.getUserContracts(userId);
        return ResponseEntity.ok(contracts);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<SmartContractDTO>> getContractsByType(@PathVariable ContractType type) {
        List<SmartContractDTO> contracts = contractService.getContractsByType(type);
        return ResponseEntity.ok(contracts);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<SmartContractDTO>> getContractsByStatus(@PathVariable ContractStatus status) {
        List<SmartContractDTO> contracts = contractService.getContractsByStatus(status);
        return ResponseEntity.ok(contracts);
    }

    @PutMapping("/{address}/pause")
    public ResponseEntity<?> pauseContract(@PathVariable String address) {
        try {
            SmartContractDTO paused = contractService.pauseContract(address);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Contrat mis en pause");
            response.put("contract", paused);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{address}/resume")
    public ResponseEntity<?> resumeContract(@PathVariable String address) {
        try {
            SmartContractDTO resumed = contractService.resumeContract(address);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Contrat réactivé");
            response.put("contract", resumed);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return buildErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<ContractStatsDTO> getContractStats() {
        ContractStatsDTO stats = contractService.getContractStats();
        return ResponseEntity.ok(stats);
    }

    private ResponseEntity<?> buildErrorResponse(String message, HttpStatus status) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("success", false);
        errorResponse.put("message", message);
        return ResponseEntity.status(status).body(errorResponse);
    }
}
