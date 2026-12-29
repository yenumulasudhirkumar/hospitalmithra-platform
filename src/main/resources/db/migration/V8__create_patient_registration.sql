CREATE TABLE patients (
    id CHAR(36) NOT NULL,
    organization_id CHAR(36) NOT NULL,
    branch_id CHAR(36) NOT NULL,
    full_name_ciphertext VARCHAR(2048) NOT NULL,
    phone_ciphertext VARCHAR(2048) NOT NULL,
    phone_fingerprint CHAR(64) NOT NULL,
    date_of_birth DATE NOT NULL,
    registration_status VARCHAR(32) NOT NULL,
    registration_consent BOOLEAN NOT NULL,
    created_by VARCHAR(255) NOT NULL,
    created_at TIMESTAMP(6) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_patients_organization FOREIGN KEY (organization_id) REFERENCES organizations (id),
    CONSTRAINT fk_patients_branch FOREIGN KEY (branch_id) REFERENCES branches (id),
    CONSTRAINT uk_patients_phone_branch UNIQUE (organization_id, branch_id, phone_fingerprint)
);

CREATE INDEX ix_patients_organization_created ON patients (organization_id, created_at);

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p
WHERE r.code IN ('PLATFORM_ADMIN', 'HOSPITAL_ADMIN', 'BRANCH_MANAGER', 'RECEPTIONIST', 'NURSE')
  AND p.code = 'patient:register'
  AND NOT EXISTS (SELECT 1 FROM role_permissions existing WHERE existing.role_id = r.id AND existing.permission_id = p.id);
