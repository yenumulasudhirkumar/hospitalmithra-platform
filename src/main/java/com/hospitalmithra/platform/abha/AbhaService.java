package com.hospitalmithra.platform.abha;
import com.hospitalmithra.platform.audit.*;
import com.hospitalmithra.platform.authorization.*;
import com.hospitalmithra.platform.identity.AuthenticatedSubject;
import com.hospitalmithra.platform.security.crypto.FieldEncryptor;
import java.util.Map;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
public class AbhaService {
    private final AbhaIntegrationPort integration; private final AbhaLinkPort links; private final FieldEncryptor encryptor; private final AuthorizationService authorization; private final AuditService audit;
    public AbhaService(AbhaIntegrationPort integration, AbhaLinkPort links, FieldEncryptor encryptor, AuthorizationService authorization, AuditService audit) { this.integration=integration; this.links=links; this.encryptor=encryptor; this.authorization=authorization; this.audit=audit; }
    public AbhaVerificationResult verifyAndLink(String organizationId, AuthenticatedSubject subject, AbhaVerificationRequest request, String correlationId) {
        authorization.require(new AuthorizationContext(subject, organizationId, null, "patient", request.patientId(), "patient:abha_verify"));
        AbhaVerificationResult result = integration.verify(request);
        if (result.status() == AbhaVerificationResult.Status.VERIFIED) {
            String normalized = request.abhaAddress().trim().toLowerCase();
            links.link(organizationId, request.patientId(), encryptor.encrypt(normalized), fingerprint(normalized), result.reference());
        }
        audit.record(organizationId, subject.subjectId(), "patient.abha.verify", "patient", request.patientId(), correlationId,
                result.status() == AbhaVerificationResult.Status.VERIFIED ? AuditOutcome.SUCCESS : AuditOutcome.FAILURE,
                Map.of("status", result.status().name(), "consent", request.consent().name()));
        return result;
    }

    private String fingerprint(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder result = new StringBuilder();
            for (byte item : digest) result.append(String.format("%02x", item));
            return result.toString();
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-256 is unavailable", exception);
        }
    }
}
