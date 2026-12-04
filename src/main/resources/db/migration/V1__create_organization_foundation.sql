CREATE TABLE organizations (
    id CHAR(36) NOT NULL,
    slug VARCHAR(120) NOT NULL,
    legal_name VARCHAR(255) NOT NULL,
    display_name VARCHAR(255) NOT NULL,
    status VARCHAR(32) NOT NULL,
    created_at TIMESTAMP(6) NOT NULL,
    updated_at TIMESTAMP(6) NOT NULL,
    version BIGINT NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    CONSTRAINT uk_organizations_slug UNIQUE (slug)
);

CREATE TABLE branches (
    id CHAR(36) NOT NULL,
    organization_id CHAR(36) NOT NULL,
    code VARCHAR(80) NOT NULL,
    name VARCHAR(255) NOT NULL,
    status VARCHAR(32) NOT NULL,
    created_at TIMESTAMP(6) NOT NULL,
    updated_at TIMESTAMP(6) NOT NULL,
    version BIGINT NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    CONSTRAINT fk_branches_organization FOREIGN KEY (organization_id) REFERENCES organizations (id),
    CONSTRAINT uk_branches_organization_code UNIQUE (organization_id, code)
);

CREATE TABLE audit_events (
    id CHAR(36) NOT NULL,
    organization_id CHAR(36),
    actor_subject_id VARCHAR(255),
    action VARCHAR(120) NOT NULL,
    resource_type VARCHAR(120) NOT NULL,
    resource_id VARCHAR(255),
    correlation_id VARCHAR(120),
    outcome VARCHAR(32) NOT NULL,
    occurred_at TIMESTAMP(6) NOT NULL,
    metadata_json JSON,
    PRIMARY KEY (id),
    CONSTRAINT fk_audit_events_organization FOREIGN KEY (organization_id) REFERENCES organizations (id)
);

CREATE INDEX ix_audit_events_organization_time
    ON audit_events (organization_id, occurred_at);
