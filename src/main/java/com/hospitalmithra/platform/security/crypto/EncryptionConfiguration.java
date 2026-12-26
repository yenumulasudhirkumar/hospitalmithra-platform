package com.hospitalmithra.platform.security.crypto;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class EncryptionConfiguration {
    @Bean
    @ConditionalOnProperty(name = "hospitalmithra.security.field-encryption.enabled", havingValue = "true")
    KeyManagementPort configuredKeyManagement(Environment environment) {
        return new ConfiguredKeyManagementAdapter(
                environment.getRequiredProperty("hospitalmithra.security.field-encryption.key-id"),
                environment.getRequiredProperty("hospitalmithra.security.field-encryption.key-base64"));
    }

    @Bean
    @ConditionalOnProperty(name = "hospitalmithra.security.field-encryption.enabled", havingValue = "true")
    FieldEncryptor fieldEncryptor(KeyManagementPort keyManagementPort) {
        return new AesGcmFieldEncryptor(keyManagementPort);
    }
}
