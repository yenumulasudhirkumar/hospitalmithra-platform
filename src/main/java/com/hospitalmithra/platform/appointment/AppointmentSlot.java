package com.hospitalmithra.platform.appointment;
import java.time.Instant;
public record AppointmentSlot(String providerUserId, String branchId, String consultationTypeId, Instant startsAt, Instant endsAt) {}
