INSERT INTO roles (id, code, scope) VALUES
    ('00000000-0000-0000-0000-000000000001', 'PLATFORM_ADMIN', 'PLATFORM'),
    ('00000000-0000-0000-0000-000000000002', 'PLATFORM_SALES', 'PLATFORM'),
    ('00000000-0000-0000-0000-000000000003', 'HOSPITAL_ADMIN', 'ORGANIZATION'),
    ('00000000-0000-0000-0000-000000000004', 'BRANCH_MANAGER', 'BRANCH'),
    ('00000000-0000-0000-0000-000000000005', 'RECEPTIONIST', 'BRANCH'),
    ('00000000-0000-0000-0000-000000000006', 'DOCTOR', 'BRANCH'),
    ('00000000-0000-0000-0000-000000000007', 'NURSE', 'BRANCH');

INSERT INTO permissions (id, code) VALUES
    ('10000000-0000-0000-0000-000000000001', 'attendance:view_own'),
    ('10000000-0000-0000-0000-000000000002', 'attendance:check_in'),
    ('10000000-0000-0000-0000-000000000003', 'attendance:check_out'),
    ('10000000-0000-0000-0000-000000000004', 'attendance:view_branch'),
    ('10000000-0000-0000-0000-000000000005', 'attendance:correct'),
    ('10000000-0000-0000-0000-000000000006', 'attendance:approve'),
    ('10000000-0000-0000-0000-000000000007', 'organization:manage_members'),
    ('10000000-0000-0000-0000-000000000008', 'patient:register'),
    ('10000000-0000-0000-0000-000000000009', 'patient:view_basic');

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r JOIN permissions p
WHERE (r.code IN ('DOCTOR', 'NURSE', 'RECEPTIONIST')
       AND p.code IN ('attendance:view_own', 'attendance:check_in', 'attendance:check_out'))
   OR (r.code = 'BRANCH_MANAGER'
       AND p.code IN ('attendance:view_own', 'attendance:check_in', 'attendance:check_out', 'attendance:view_branch', 'attendance:correct', 'attendance:approve'))
   OR (r.code = 'HOSPITAL_ADMIN'
       AND p.code IN ('organization:manage_members', 'patient:register', 'patient:view_basic'))
   OR (r.code = 'RECEPTIONIST'
       AND p.code IN ('patient:register', 'patient:view_basic'))
   OR (r.code = 'PLATFORM_ADMIN');
