package com.lidcoin.smart.contrat.domain.enums;

public enum ExecutionStatus {
    PENDING("En attente", "Exécution en attente"),
    RUNNING("En cours", "Exécution en cours"),
    SUCCESS("Succès", "Exécution réussie"),
    FAILED("Échec", "Exécution échouée"),
    REVERTED("Annulé", "Transaction annulée");

    private final String displayName;
    private final String description;

    ExecutionStatus(String displayName, String description) {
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
