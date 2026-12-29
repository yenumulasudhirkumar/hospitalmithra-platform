package com.hospitalmithra.platform.abha;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;
public class JdbcAbhaLinkAdapter implements AbhaLinkPort {
    private final JdbcTemplate jdbc;
    public JdbcAbhaLinkAdapter(JdbcTemplate jdbc) { this.jdbc = jdbc; }
    @Override @Transactional public void link(String organizationId, String patientId, String ciphertext, String fingerprint, String reference) {
        String existingPatient = jdbc.query("SELECT patient_id FROM patient_abha_links WHERE organization_id=? AND abha_address_fingerprint=?",
                rs -> rs.next() ? rs.getString(1) : null, organizationId, fingerprint);
        if (existingPatient != null && !existingPatient.equals(patientId)) {
            throw new IllegalArgumentException("ABHA address is already linked to another patient");
        }
        Timestamp now = Timestamp.from(Instant.now());
        if (existingPatient != null) {
            jdbc.update("UPDATE patient_abha_links SET abha_address_ciphertext=?, verification_reference=?, verified_at=?, status='VERIFIED' WHERE organization_id=? AND patient_id=?",
                    ciphertext, reference, now, organizationId, patientId);
        } else {
            jdbc.update("INSERT INTO patient_abha_links (id,organization_id,patient_id,abha_address_ciphertext,abha_address_fingerprint,verification_reference,verified_at,status) VALUES (?,?,?,?,?,?,?,'VERIFIED')",
                    UUID.randomUUID().toString(), organizationId, patientId, ciphertext, fingerprint, reference, now);
        }
    }
}
