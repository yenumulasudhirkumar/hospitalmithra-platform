package com.hospitalmithra.platform.audit;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class AuditPersistenceConfiguration {
    @Bean
    ObjectMapper auditObjectMapper() {
        return new ObjectMapper();
    }

    @Bean
    AuditEventPort auditEventPort(JdbcTemplate jdbcTemplate, ObjectMapper objectMapper) {
        return new JdbcAuditEventAdapter(jdbcTemplate, objectMapper);
    }

    @Bean
    AuditService auditService(AuditEventPort auditEventPort) {
        return new AuditService(auditEventPort);
    }

    @Bean
    AuthorizationAuditAdapter authorizationAuditAdapter(AuditService auditService) {
        return new AuthorizationAuditAdapter(auditService);
    }
}
