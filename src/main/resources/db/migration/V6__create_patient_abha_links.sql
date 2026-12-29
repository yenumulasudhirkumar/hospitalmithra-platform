CREATE TABLE patient_abha_links (
    id CHAR(36) NOT NULL,
    organization_id CHAR(36) NOT NULL,
    patient_id CHAR(36) NOT NULL,
    abha_address_ciphertext VARCHAR(2048) NOT NULL,
    abha_address_fingerprint CHAR(64) NOT NULL,
    verification_reference VARCHAR(255) NOT NULL,
    verified_at TIMESTAMP(6) NOT NULL,
    status VARCHAR(32) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_patient_abha_links_organization FOREIGN KEY (organization_id) REFERENCES organizations (id),
    CONSTRAINT uk_patient_abha_links_patient UNIQUE (organization_id, patient_id)
    ,CONSTRAINT uk_patient_abha_links_address UNIQUE (organization_id, abha_address_fingerprint)
);
