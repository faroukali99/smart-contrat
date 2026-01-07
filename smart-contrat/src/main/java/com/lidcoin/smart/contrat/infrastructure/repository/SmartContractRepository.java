package com.lidcoin.smart.contrat.infrastructure.repository;

import com.lidcoin.smart.contrat.domain.enums.ContractStatus;
import com.lidcoin.smart.contrat.domain.enums.ContractType;
import com.lidcoin.smart.contrat.domain.model.SmartContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SmartContractRepository extends JpaRepository<SmartContract, Long> {

    Optional<SmartContract> findByContractAddress(String contractAddress);

    List<SmartContract> findByCreatorId(Long creatorId);

    List<SmartContract> findByOwnerId(Long ownerId);

    List<SmartContract> findByStatus(ContractStatus status);

    List<SmartContract> findByContractType(ContractType contractType);

    @Query("SELECT sc FROM SmartContract sc WHERE sc.creatorId = :userId OR sc.ownerId = :userId")
    List<SmartContract> findByUserId(@Param("userId") Long userId);

    @Query("SELECT sc FROM SmartContract sc WHERE sc.status = :status AND sc.contractType = :type")
    List<SmartContract> findByStatusAndType(@Param("status") ContractStatus status, @Param("type") ContractType type);

    List<SmartContract> findByIsVerified(Boolean isVerified);

    @Query("SELECT sc FROM SmartContract sc WHERE sc.createdDate BETWEEN :startDate AND :endDate")
    List<SmartContract> findByCreatedDateBetween(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COUNT(sc) FROM SmartContract sc WHERE sc.status = :status")
    Long countByStatus(@Param("status") ContractStatus status);

    @Query("SELECT sc FROM SmartContract sc WHERE sc.status = :status ORDER BY sc.executionCount DESC")
    List<SmartContract> findMostExecutedContracts(@Param("status") ContractStatus status);

    boolean existsByContractAddress(String contractAddress);

    @Query("SELECT sc FROM SmartContract sc WHERE sc.contractName LIKE %:name%")
    List<SmartContract> searchByName(@Param("name") String name);
}