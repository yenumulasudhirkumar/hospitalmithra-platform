INSERT INTO permissions (id, code) VALUES ('00000000-0000-0000-0000-000000000061', 'patient:abha_verify');
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p
WHERE r.code IN ('PLATFORM_ADMIN', 'HOSPITAL_ADMIN', 'RECEPTIONIST', 'NURSE')
  AND p.code = 'patient:abha_verify';
