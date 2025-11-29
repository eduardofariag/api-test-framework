package com.eduardograngeiro.apitest.auth;

import com.eduardograngeiro.apitest.config.AuthConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuthStrategyFactory {

    private static final Logger log = LoggerFactory.getLogger(AuthStrategyFactory.class);

    private AuthStrategyFactory() {
        // Construtor privado para classe utilitária
    }

    public static AuthStrategy create(AuthConfig authConfig) {
        if (authConfig == null) {
            log.warn("AuthConfig é null, retornando NoAuthStrategy");
            return new NoAuthStrategy();
        }

        log.debug("Criando estratégia de autenticação: {}", authConfig.getAuthType());

        switch (authConfig.getAuthType()) {
            case NONE:
                return new NoAuthStrategy();

            case BASIC:
                validateBasicAuth(authConfig);
                return new BasicAuthStrategy(authConfig);

            case BEARER_TOKEN:
                validateBearerToken(authConfig);
                return new BearerTokenStrategy(authConfig);

            case API_KEY:
                validateApiKey(authConfig);
                return new ApiKeyStrategy(authConfig);

            case OAUTH2:
                validateOAuth2(authConfig);
                return new OAuth2Strategy(authConfig);

            default:
                throw new IllegalArgumentException(
                    "Tipo de autenticação não suportado: " + authConfig.getAuthType()
                );
        }
    }

    private static void validateBasicAuth(AuthConfig config) {
        if (config.getUsername() == null || config.getUsername().isEmpty()) {
            throw new IllegalArgumentException("Username é obrigatório para Basic Auth");
        }
        if (config.getPassword() == null || config.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password é obrigatório para Basic Auth");
        }
        log.info("Basic Auth configurado para usuário: {}", config.getUsername());
    }

    private static void validateBearerToken(AuthConfig config) {
        if (config.getToken() == null || config.getToken().isEmpty()) {
            throw new IllegalArgumentException("Token é obrigatório para Bearer Token Auth");
        }
        log.info("Bearer Token Auth configurado");
    }

    private static void validateApiKey(AuthConfig config) {
        if (config.getApiKeyName() == null || config.getApiKeyName().isEmpty()) {
            throw new IllegalArgumentException("API Key Name é obrigatório para API Key Auth");
        }
        if (config.getApiKeyValue() == null || config.getApiKeyValue().isEmpty()) {
            throw new IllegalArgumentException("API Key Value é obrigatório para API Key Auth");
        }
        if (config.getApiKeyLocation() == null) {
            throw new IllegalArgumentException("API Key Location é obrigatório para API Key Auth");
        }
        log.info("API Key Auth configurado: {} em {}", 
                config.getApiKeyName(), config.getApiKeyLocation());
    }

    private static void validateOAuth2(AuthConfig config) {
        if (config.getClientId() == null || config.getClientId().isEmpty()) {
            throw new IllegalArgumentException("Client ID é obrigatório para OAuth2");
        }
        if (config.getClientSecret() == null || config.getClientSecret().isEmpty()) {
            throw new IllegalArgumentException("Client Secret é obrigatório para OAuth2");
        }
        if (config.getTokenUrl() == null || config.getTokenUrl().isEmpty()) {
            throw new IllegalArgumentException("Token URL é obrigatório para OAuth2");
        }
        log.info("OAuth2 Auth configurado para Client ID: {}", config.getClientId());
    }

    public static AuthStrategy createBasicAuth(String username, String password) {
        AuthConfig config = AuthConfig.basicAuth(username, password);
        return create(config);
    }

    public static AuthStrategy createBearerToken(String token) {
        AuthConfig config = AuthConfig.bearerToken(token);
        return create(config);
    }

    public static AuthStrategy createApiKey(String keyName, String keyValue, 
                                           AuthConfig.ApiKeyLocation location) {
        AuthConfig config = AuthConfig.apiKey(keyName, keyValue, location);
        return create(config);
    }

    public static AuthStrategy createOAuth2(String clientId, String clientSecret, 
                                           String tokenUrl, String scope) {
        AuthConfig config = AuthConfig.oauth2(clientId, clientSecret, tokenUrl, scope);
        return create(config);
    }
}
