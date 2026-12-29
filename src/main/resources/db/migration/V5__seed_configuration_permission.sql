INSERT INTO permissions (id, code) VALUES ('00000000-0000-0000-0000-000000000051', 'organization:manage_configuration');
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p
WHERE r.code IN ('PLATFORM_ADMIN', 'HOSPITAL_ADMIN', 'BRANCH_MANAGER')
  AND p.code = 'organization:manage_configuration';
