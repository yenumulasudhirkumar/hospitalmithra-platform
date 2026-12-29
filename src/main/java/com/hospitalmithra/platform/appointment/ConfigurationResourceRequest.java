package com.hospitalmithra.platform.appointment;
import jakarta.validation.constraints.*;
public record ConfigurationResourceRequest(@NotBlank String code, @NotBlank String name, Integer durationMinutes) {}
