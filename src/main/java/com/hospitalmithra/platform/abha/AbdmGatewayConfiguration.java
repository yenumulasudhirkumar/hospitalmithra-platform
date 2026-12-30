package com.hospitalmithra.platform.abha;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class AbdmGatewayConfiguration {
    private final String gatewayUrl; private final String sessionPath; private final String clientId; private final String clientSecret; private final String callbackBaseUrl;
    public AbdmGatewayConfiguration(@Value("${hospitalmithra.abdm.gateway-url}") String gatewayUrl, @Value("${hospitalmithra.abdm.session-path}") String sessionPath,
                                    @Value("${hospitalmithra.abdm.client-id}") String clientId, @Value("${hospitalmithra.abdm.client-secret}") String clientSecret,
                                    @Value("${hospitalmithra.abdm.callback-base-url}") String callbackBaseUrl) {
        this.gatewayUrl = gatewayUrl; this.sessionPath = sessionPath; this.clientId = clientId; this.clientSecret = clientSecret; this.callbackBaseUrl = callbackBaseUrl;
    }
    public String gatewayUrl() { return gatewayUrl; }
    public String sessionPath() { return sessionPath; }
    public String clientId() { return clientId; }
    public String clientSecret() { return clientSecret; }
    public String callbackBaseUrl() { return callbackBaseUrl; }
    @Bean RestClient.Builder restClientBuilder() { return RestClient.builder(); }
    @Bean AbdmGatewaySessionClient abdmGatewaySessionClient(RestClient.Builder builder) { return new AbdmGatewaySessionClient(builder, this); }
}
