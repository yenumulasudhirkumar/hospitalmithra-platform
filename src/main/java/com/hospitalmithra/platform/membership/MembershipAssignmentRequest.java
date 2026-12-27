package com.hospitalmithra.platform.membership;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
public record MembershipAssignmentRequest(@NotBlank String issuer, @NotBlank String subjectId,
        @NotBlank @Email String verifiedEmail, @NotBlank String roleCode, String branchId) {}
