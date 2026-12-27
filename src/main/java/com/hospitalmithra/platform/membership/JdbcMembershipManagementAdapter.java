package com.hospitalmithra.platform.membership;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;

public class JdbcMembershipManagementAdapter implements MembershipManagementPort {
    private final JdbcTemplate jdbc;
    public JdbcMembershipManagementAdapter(JdbcTemplate jdbc) { this.jdbc = jdbc; }
    @Override @Transactional
    public MembershipAssignmentResult assign(String organizationId, MembershipAssignmentRequest request) {
        String userId = jdbc.query("SELECT u.id FROM platform_users u JOIN external_identities ei ON ei.user_id=u.id WHERE ei.issuer=? AND ei.subject_id=?",
                rs -> rs.next() ? rs.getString(1) : null, request.issuer(), request.subjectId());
        Instant now = Instant.now();
        if (userId == null) {
            userId = UUID.randomUUID().toString();
            jdbc.update("INSERT INTO platform_users (id,status,created_at,updated_at) VALUES (?,'ACTIVE',?,?)", userId, Timestamp.from(now), Timestamp.from(now));
            jdbc.update("INSERT INTO external_identities (id,user_id,issuer,subject_id,verified_email,created_at) VALUES (?,?,?,?,?,?)",
                    UUID.randomUUID().toString(), userId, request.issuer(), request.subjectId(), request.verifiedEmail(), Timestamp.from(now));
        }
        String membershipId = jdbc.query("SELECT id FROM organization_memberships WHERE user_id=? AND organization_id=?",
                rs -> rs.next() ? rs.getString(1) : null, userId, organizationId);
        if (membershipId == null) {
            membershipId = UUID.randomUUID().toString();
            jdbc.update("INSERT INTO organization_memberships (id,user_id,organization_id,status,valid_from,created_at,updated_at) VALUES (?,?,?,'ACTIVE',?,?,?)",
                    membershipId, userId, organizationId, Timestamp.from(now), Timestamp.from(now), Timestamp.from(now));
        } else jdbc.update("UPDATE organization_memberships SET status='ACTIVE',updated_at=? WHERE id=?", Timestamp.from(now), membershipId);
        String roleId = jdbc.query("SELECT id FROM roles WHERE code=?", rs -> rs.next() ? rs.getString(1) : null, request.roleCode());
        if (roleId == null) throw new IllegalArgumentException("Unknown role code");
        jdbc.update("INSERT IGNORE INTO membership_roles (membership_id,role_id) VALUES (?,?)", membershipId, roleId);
        if (request.branchId() != null && !request.branchId().isBlank()) {
            Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM branches WHERE id=? AND organization_id=?", Integer.class, request.branchId(), organizationId);
            if (count == null || count == 0) throw new IllegalArgumentException("Branch does not belong to organization");
            jdbc.update("INSERT IGNORE INTO membership_branches (membership_id,branch_id) VALUES (?,?)", membershipId, request.branchId());
        }
        return new MembershipAssignmentResult(membershipId, userId, organizationId, request.roleCode(), request.branchId(), "ACTIVE");
    }
}
