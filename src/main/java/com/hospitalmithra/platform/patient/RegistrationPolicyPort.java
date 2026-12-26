package com.hospitalmithra.platform.patient;

import java.util.List;

public interface RegistrationPolicyPort {
    List<RegistrationRequirement> requirementsFor(String organizationId, String branchId, CareContext careContext);
}
