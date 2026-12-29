package com.hospitalmithra.platform.patient;

import com.hospitalmithra.platform.audit.AuditService;
import com.hospitalmithra.platform.security.crypto.FieldEncryptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class ReceptionPatientRegistrationConfiguration {
    @Bean ReceptionPatientRegistrationService receptionPatientRegistrationService(JdbcTemplate jdbc, FieldEncryptor encryptor, AuditService audit) {
        return new ReceptionPatientRegistrationService(jdbc, encryptor, audit);
    }
}
