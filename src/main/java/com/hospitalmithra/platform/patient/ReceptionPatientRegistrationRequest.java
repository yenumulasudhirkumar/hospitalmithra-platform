package com.hospitalmithra.platform.patient;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record ReceptionPatientRegistrationRequest(
        @NotBlank String branchId,
        @NotBlank String fullName,
        @NotBlank String phone,
        @NotNull LocalDate dateOfBirth,
        boolean registrationConsent) { }
