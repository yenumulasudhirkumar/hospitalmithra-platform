CREATE TABLE platform_users (
    id CHAR(36) NOT NULL,
    status VARCHAR(32) NOT NULL,
    created_at TIMESTAMP(6) NOT NULL,
    updated_at TIMESTAMP(6) NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE external_identities (
    id CHAR(36) NOT NULL,
    user_id CHAR(36) NOT NULL,
    issuer VARCHAR(500) NOT NULL,
    subject_id VARCHAR(255) NOT NULL,
    verified_email VARCHAR(320) NOT NULL,
    created_at TIMESTAMP(6) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_external_identity_user FOREIGN KEY (user_id) REFERENCES platform_users (id),
    CONSTRAINT uk_external_identity_subject UNIQUE (issuer, subject_id)
);

CREATE TABLE roles (
    id CHAR(36) NOT NULL,
    code VARCHAR(120) NOT NULL,
    scope VARCHAR(32) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_roles_code UNIQUE (code)
);

CREATE TABLE permissions (
    id CHAR(36) NOT NULL,
    code VARCHAR(160) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_permissions_code UNIQUE (code)
);

CREATE TABLE role_permissions (
    role_id CHAR(36) NOT NULL,
    permission_id CHAR(36) NOT NULL,
    PRIMARY KEY (role_id, permission_id),
    CONSTRAINT fk_role_permissions_role FOREIGN KEY (role_id) REFERENCES roles (id),
    CONSTRAINT fk_role_permissions_permission FOREIGN KEY (permission_id) REFERENCES permissions (id)
);

CREATE TABLE organization_memberships (
    id CHAR(36) NOT NULL,
    user_id CHAR(36) NOT NULL,
    organization_id CHAR(36) NOT NULL,
    status VARCHAR(32) NOT NULL,
    valid_from TIMESTAMP(6) NOT NULL,
    valid_until TIMESTAMP(6),
    created_at TIMESTAMP(6) NOT NULL,
    updated_at TIMESTAMP(6) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_membership_user FOREIGN KEY (user_id) REFERENCES platform_users (id),
    CONSTRAINT fk_membership_organization FOREIGN KEY (organization_id) REFERENCES organizations (id),
    CONSTRAINT uk_membership_user_organization UNIQUE (user_id, organization_id)
);

CREATE TABLE membership_roles (
    membership_id CHAR(36) NOT NULL,
    role_id CHAR(36) NOT NULL,
    PRIMARY KEY (membership_id, role_id),
    CONSTRAINT fk_membership_roles_membership FOREIGN KEY (membership_id) REFERENCES organization_memberships (id),
    CONSTRAINT fk_membership_roles_role FOREIGN KEY (role_id) REFERENCES roles (id)
);

CREATE TABLE membership_branches (
    membership_id CHAR(36) NOT NULL,
    branch_id CHAR(36) NOT NULL,
    PRIMARY KEY (membership_id, branch_id),
    CONSTRAINT fk_membership_branches_membership FOREIGN KEY (membership_id) REFERENCES organization_memberships (id),
    CONSTRAINT fk_membership_branches_branch FOREIGN KEY (branch_id) REFERENCES branches (id)
);

CREATE INDEX ix_external_identities_user ON external_identities (user_id);
CREATE INDEX ix_memberships_organization_status ON organization_memberships (organization_id, status);
