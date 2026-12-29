package com.hospitalmithra.platform.abha;
import com.hospitalmithra.platform.audit.AuditService;
import com.hospitalmithra.platform.authorization.AuthorizationService;
import com.hospitalmithra.platform.security.crypto.FieldEncryptor;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
@Configuration public class AbhaConfiguration {
    @Bean AbhaIntegrationPort abhaIntegrationPort() { return new MockAbhaIntegrationAdapter(); }
    @Bean AbhaLinkPort abhaLinkPort(JdbcTemplate jdbc) { return new JdbcAbhaLinkAdapter(jdbc); }
    @Bean AbhaService abhaService(AbhaIntegrationPort integration, AbhaLinkPort links, FieldEncryptor encryptor, AuthorizationService authorization, AuditService audit) { return new AbhaService(integration, links, encryptor, authorization, audit); }
}
