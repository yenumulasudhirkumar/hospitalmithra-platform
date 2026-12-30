package com.hospitalmithra.platform.abha;

import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;
import java.util.Map;

/** Exchanges sandbox credentials for a short-lived gateway session token. */
public class AbdmGatewaySessionClient {
    private final RestClient client;
    private final AbdmGatewayConfiguration config;

    public AbdmGatewaySessionClient(RestClient.Builder builder, AbdmGatewayConfiguration config) {
        this.client = builder.baseUrl(config.gatewayUrl()).build();
        this.config = config;
    }

    public String createSession() {
        if (config.clientId() == null || config.clientId().isBlank()
                || config.clientSecret() == null || config.clientSecret().isBlank()) {
            throw new IllegalStateException("ABDM sandbox credentials are not configured");
        }
        Map<?, ?> response = client.post().uri(config.sessionPath()).contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("clientId", config.clientId(), "clientSecret", config.clientSecret()))
                .retrieve().body(Map.class);
        Object token = response == null ? null : response.get("accessToken");
        if (!(token instanceof String value) || value.isBlank()) throw new IllegalStateException("ABDM session response did not contain accessToken");
        return value;
    }
}
