package com.hospitalmithra.platform.abha;

import com.hospitalmithra.platform.audit.*;
import com.hospitalmithra.platform.authorization.*;
import com.hospitalmithra.platform.identity.AuthenticatedSubject;
import com.hospitalmithra.platform.security.crypto.FieldEncryptor;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AbhaServiceTest {
    private static final AuthenticatedSubject SUBJECT =
            new AuthenticatedSubject("issuer", "subject", "reception@example.com");

    @Test
    void verifiedAbhaIsEncryptedLinkedAndAudited() {
        RecordingLink link = new RecordingLink();
        List<AuditEvent> events = new ArrayList<>();
        AbhaService service = service(new MockAbhaIntegrationAdapter(), link, events, true);

        AbhaVerificationResult result = service.verifyAndLink("org-1", SUBJECT,
                new AbhaVerificationRequest("patient-1", "P-123@sbx", "123456", AbhaConsentDecision.GRANTED), "corr-1");

        assertEquals(AbhaVerificationResult.Status.VERIFIED, result.status());
        assertEquals("encrypted:P-123@sbx", link.ciphertext);
        assertNotEquals("P-123@sbx", link.fingerprint);
        assertEquals("patient.abha.verify", events.getFirst().action());
        assertEquals(AuditOutcome.SUCCESS, events.getFirst().outcome());
    }

    @Test
    void refusalDoesNotPersistOrExposeAnAbhaLink() {
        RecordingLink link = new RecordingLink();
        List<AuditEvent> events = new ArrayList<>();
        AbhaService service = service(new MockAbhaIntegrationAdapter(), link, events, true);

        AbhaVerificationResult result = service.verifyAndLink("org-1", SUBJECT,
                new AbhaVerificationRequest("patient-1", "P-123@sbx", null, AbhaConsentDecision.REFUSED), "corr-2");

        assertEquals(AbhaVerificationResult.Status.REFUSED, result.status());
        assertNull(link.ciphertext);
        assertEquals(AuditOutcome.FAILURE, events.getFirst().outcome());
    }

    @Test
    void missingPermissionPreventsExternalVerificationAndLinking() {
        RecordingLink link = new RecordingLink();
        AbhaService service = service(new MockAbhaIntegrationAdapter(), link, new ArrayList<>(), false);

        assertThrows(AuthorizationDeniedException.class, () -> service.verifyAndLink("org-1", SUBJECT,
                new AbhaVerificationRequest("patient-1", "P-123@sbx", "123456", AbhaConsentDecision.GRANTED), "corr-3"));
        assertNull(link.ciphertext);
    }

    private AbhaService service(AbhaIntegrationPort integration, RecordingLink link,
                                List<AuditEvent> events, boolean allowed) {
        FieldEncryptor encryptor = new FieldEncryptor() {
            public String encrypt(String plaintext) { return "encrypted:" + plaintext; }
            public String decrypt(String ciphertext) { return ciphertext.substring("encrypted:".length()); }
        };
        AuthorizationService authorization = new AuthorizationService(new AuthorizationPolicyPipeline(List.of(
                new AuthorizationPolicy() {
                    public String name() { return "test-permission"; }
                    public PolicyDecision evaluate(AuthorizationContext context) {
                        return allowed ? PolicyDecision.allow(name()) : PolicyDecision.deny(name(), "permission_denied");
                    }
                }), null));
        AuditService audit = new AuditService(events::add);
        return new AbhaService(integration, link, encryptor, authorization, audit);
    }

    private static final class RecordingLink implements AbhaLinkPort {
        private String ciphertext;
        private String fingerprint;
        public void link(String organizationId, String patientId, String addressCiphertext, String addressFingerprint, String reference) {
            this.ciphertext = addressCiphertext;
            this.fingerprint = addressFingerprint;
        }
    }
}
