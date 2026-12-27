package com.hospitalmithra.platform.authorization;

import com.hospitalmithra.platform.identity.AuthenticatedSubject;
import org.springframework.jdbc.core.JdbcTemplate;

/** MySQL-backed adapters for the authorization ports. */
public final class JdbcAuthorizationAdapters {
    private JdbcAuthorizationAdapters() { }

    public static ActiveMembershipPort memberships(JdbcTemplate jdbc) {
        return (subject, organizationId) -> jdbc.queryForObject("""
                SELECT EXISTS (
                    SELECT 1
                    FROM platform_users u
                    JOIN external_identities ei ON ei.user_id = u.id
                    JOIN organization_memberships m ON m.user_id = u.id
                    WHERE ei.issuer = ? AND ei.subject_id = ?
                      AND m.organization_id = ? AND m.status = 'ACTIVE'
                      AND (m.valid_until IS NULL OR m.valid_until > UTC_TIMESTAMP(6))
                )
                """, Boolean.class, subject.issuer(), subject.subjectId(), organizationId);
    }

    public static BranchAccessPort branches(JdbcTemplate jdbc) {
        return (subject, organizationId, branchId) -> jdbc.queryForObject("""
                SELECT EXISTS (
                    SELECT 1
                    FROM platform_users u
                    JOIN external_identities ei ON ei.user_id = u.id
                    JOIN organization_memberships m ON m.user_id = u.id
                    JOIN membership_branches mb ON mb.membership_id = m.id
                    JOIN branches b ON b.id = mb.branch_id AND b.organization_id = m.organization_id
                    WHERE ei.issuer = ? AND ei.subject_id = ?
                      AND m.organization_id = ? AND mb.branch_id = ?
                      AND m.status = 'ACTIVE'
                )
                """, Boolean.class, subject.issuer(), subject.subjectId(), organizationId, branchId);
    }

    public static PermissionGrantPort permissions(JdbcTemplate jdbc) {
        return (subject, organizationId, branchId, action) -> jdbc.queryForObject("""
                SELECT EXISTS (
                    SELECT 1
                    FROM platform_users u
                    JOIN external_identities ei ON ei.user_id = u.id
                    JOIN organization_memberships m ON m.user_id = u.id
                    JOIN membership_roles mr ON mr.membership_id = m.id
                    JOIN role_permissions rp ON rp.role_id = mr.role_id
                    JOIN permissions p ON p.id = rp.permission_id
                    WHERE ei.issuer = ? AND ei.subject_id = ?
                      AND m.organization_id = ? AND p.code = ?
                      AND m.status = 'ACTIVE'
                      AND (m.valid_until IS NULL OR m.valid_until > UTC_TIMESTAMP(6))
                      AND (m.id IN (SELECT membership_id FROM membership_branches WHERE branch_id = ?)
                           OR m.id IN (SELECT membership_id FROM membership_roles WHERE role_id IN
                               (SELECT id FROM roles WHERE scope IN ('ORGANIZATION', 'PLATFORM'))))
                )
                """, Boolean.class, subject.issuer(), subject.subjectId(), organizationId, action, branchId);
    }
}
