package com.eduardograngeiro.apitest.config;

public class AuthConfig {

    public enum AuthType {
        NONE,
        BASIC,
        BEARER_TOKEN,
        API_KEY,
        OAUTH2
    }

    private AuthType authType;
    private String username;
    private String password;
    private String token;
    private String apiKeyName;
    private String apiKeyValue;
    private ApiKeyLocation apiKeyLocation;
    private String clientId;
    private String clientSecret;
    private String tokenUrl;
    private String scope;

    public enum ApiKeyLocation {
        HEADER,
        QUERY_PARAM
    }

    // Getters e Setters
    public AuthType getAuthType() { return authType; }
    public void setAuthType(AuthType authType) { this.authType = authType; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getApiKeyName() { return apiKeyName; }
    public void setApiKeyName(String apiKeyName) { this.apiKeyName = apiKeyName; }

    public String getApiKeyValue() { return apiKeyValue; }
    public void setApiKeyValue(String apiKeyValue) { this.apiKeyValue = apiKeyValue; }

    public ApiKeyLocation getApiKeyLocation() { return apiKeyLocation; }
    public void setApiKeyLocation(ApiKeyLocation apiKeyLocation) { this.apiKeyLocation = apiKeyLocation; }

    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }

    public String getClientSecret() { return clientSecret; }
    public void setClientSecret(String clientSecret) { this.clientSecret = clientSecret; }

    public String getTokenUrl() { return tokenUrl; }
    public void setTokenUrl(String tokenUrl) { this.tokenUrl = tokenUrl; }

    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }

    // Métodos estáticos
    public static AuthConfig noAuth() {
        AuthConfig config = new AuthConfig();
        config.setAuthType(AuthType.NONE);
        return config;
    }

    public static AuthConfig basicAuth(String username, String password) {
        AuthConfig config = new AuthConfig();
        config.setAuthType(AuthType.BASIC);
        config.setUsername(username);
        config.setPassword(password);
        return config;
    }

    public static AuthConfig bearerToken(String token) {
        AuthConfig config = new AuthConfig();
        config.setAuthType(AuthType.BEARER_TOKEN);
        config.setToken(token);
        return config;
    }

    public static AuthConfig apiKey(String keyName, String keyValue, ApiKeyLocation location) {
        AuthConfig config = new AuthConfig();
        config.setAuthType(AuthType.API_KEY);
        config.setApiKeyName(keyName);
        config.setApiKeyValue(keyValue);
        config.setApiKeyLocation(location);
        return config;
    }

    public static AuthConfig oauth2(String clientId, String clientSecret, String tokenUrl, String scope) {
        AuthConfig config = new AuthConfig();
        config.setAuthType(AuthType.OAUTH2);
        config.setClientId(clientId);
        config.setClientSecret(clientSecret);
        config.setTokenUrl(tokenUrl);
        config.setScope(scope);
        return config;
    }
}
