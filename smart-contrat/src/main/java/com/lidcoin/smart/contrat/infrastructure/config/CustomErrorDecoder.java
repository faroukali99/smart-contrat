// CustomErrorDecoder.java
package com.lidcoin.smart.contrat.infrastructure.config;

import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CustomErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder defaultErrorDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        log.error("Erreur Feign - Méthode: {}, Status: {}", methodKey, response.status());

        switch (response.status()) {
            case 400:
                return new RuntimeException("Requête invalide au service externe");
            case 404:
                return new RuntimeException("Ressource non trouvée sur le service externe");
            case 500:
                return new RuntimeException("Erreur interne du service externe");
            case 503:
                return new RuntimeException("Service externe indisponible");
            default:
                return defaultErrorDecoder.decode(methodKey, response);
        }
    }
}