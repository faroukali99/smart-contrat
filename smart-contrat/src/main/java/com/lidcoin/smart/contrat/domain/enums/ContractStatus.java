package com.lidcoin.smart.contrat.domain.enums;

public enum ContractStatus {
    DRAFT("Brouillon", "Contrat en cours de création"),
    PENDING_DEPLOYMENT("En attente de déploiement", "Contrat prêt pour le déploiement"),
    DEPLOYING("En cours de déploiement", "Déploiement en cours"),
    DEPLOYED("Déployé", "Contrat déployé avec succès"),
    ACTIVE("Actif", "Contrat actif et opérationnel"),
    PAUSED("En pause", "Contrat temporairement suspendu"),
    TERMINATED("Terminé", "Contrat terminé"),
    FAILED("Échec", "Échec du déploiement ou de l'exécution");

    private final String displayName;
    private final String description;

    ContractStatus(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public boolean canExecute() {
        return this == DEPLOYED || this == ACTIVE;
    }

    public boolean canPause() {
        return this == ACTIVE;
    }

    public boolean canResume() {
        return this == PAUSED;
    }
}
