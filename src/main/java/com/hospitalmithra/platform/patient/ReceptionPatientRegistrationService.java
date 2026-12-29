package com.hospitalmithra.platform.patient;

import com.hospitalmithra.platform.audit.*;
import com.hospitalmithra.platform.security.crypto.FieldEncryptor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.HexFormat;
import java.util.Map;
import java.util.UUID;

public class ReceptionPatientRegistrationService {
    private final JdbcTemplate jdbc;
    private final FieldEncryptor encryptor;
    private final AuditService audit;

    public ReceptionPatientRegistrationService(JdbcTemplate jdbc, FieldEncryptor encryptor, AuditService audit) {
        this.jdbc = jdbc; this.encryptor = encryptor; this.audit = audit;
    }

    @Transactional
    public ReceptionPatientRegistrationResult register(String organizationId, String actor, ReceptionPatientRegistrationRequest request, String correlationId) {
        if (!request.registrationConsent()) throw new IllegalArgumentException("Registration consent is required");
        String phone = request.phone().replaceAll("\\D", "");
        if (!phone.matches("[6-9]\\d{9}")) throw new IllegalArgumentException("Invalid Indian mobile number");
        String fingerprint = sha256(phone);
        Integer existing = jdbc.queryForObject("SELECT COUNT(*) FROM patients WHERE organization_id=? AND branch_id=? AND phone_fingerprint=?",
                Integer.class, organizationId, request.branchId(), fingerprint);
        if (existing != null && existing > 0) {
            audit.record(organizationId, actor, "patient.register.duplicate", "patient", null, correlationId,
                    AuditOutcome.SUCCESS, Map.of("branch_id", request.branchId()));
            return new ReceptionPatientRegistrationResult(null, "DUPLICATE_REVIEW_REQUIRED", true);
        }
        String id = UUID.randomUUID().toString();
        jdbc.update("INSERT INTO patients (id,organization_id,branch_id,full_name_ciphertext,phone_ciphertext,phone_fingerprint,date_of_birth,registration_status,registration_consent,created_by,created_at) VALUES (?,?,?,?,?,?,?,?,?,?,?)",
                id, organizationId, request.branchId(), encryptor.encrypt(request.fullName().trim()), encryptor.encrypt(phone), fingerprint,
                request.dateOfBirth(), "ACTIVE", true, actor, Instant.now());
        audit.record(organizationId, actor, "patient.register", "patient", id, correlationId, AuditOutcome.SUCCESS,
                Map.of("branch_id", request.branchId(), "registration_status", "ACTIVE"));
        return new ReceptionPatientRegistrationResult(id, "ACTIVE", false);
    }

    private static String sha256(String value) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8))); }
        catch (Exception e) { throw new IllegalStateException("SHA-256 unavailable", e); }
    }
}
