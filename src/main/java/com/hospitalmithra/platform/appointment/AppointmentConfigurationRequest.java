package com.hospitalmithra.platform.appointment;
import jakarta.validation.constraints.*;
public record AppointmentConfigurationRequest(@NotBlank String branchId, @NotBlank String providerUserId,
        String departmentId, @NotBlank String consultationTypeId, @Min(1) @Max(7) int dayOfWeek,
        @NotBlank String startTime, @NotBlank String endTime, @Min(5) @Max(480) int slotDurationMinutes) {}
