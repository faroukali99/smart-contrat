package com.lidcoin.smart.contrat.domain.enums;

public enum ContractType {
    TOKEN("Token Contract", "Gestion de tokens"),
    PAYMENT("Payment Contract", "Contrat de paiement"),
    ESCROW("Escrow Contract", "Contrat d'entiercement"),
    GOVERNANCE("Governance Contract", "Contrat de gouvernance"),
    STAKING("Staking Contract", "Contrat de staking"),
    LENDING("Lending Contract", "Contrat de prêt"),
    EXCHANGE("Exchange Contract", "Contrat d'échange"),
    MULTISIG("MultiSig Contract", "Contrat multi-signatures"),
    TIMELOCK("TimeLock Contract", "Contrat avec verrouillage temporel"),
    CUSTOM("Custom Contract", "Contrat personnalisé");

    private final String displayName;
    private final String description;

    ContractType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }
}


