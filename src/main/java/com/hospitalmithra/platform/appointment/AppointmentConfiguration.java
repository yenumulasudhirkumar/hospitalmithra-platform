package com.hospitalmithra.platform.appointment;
import java.time.DayOfWeek;
import java.time.LocalTime;
public record AppointmentConfiguration(String organizationId, String branchId, String providerUserId, String consultationTypeId, DayOfWeek dayOfWeek, LocalTime startTime, LocalTime endTime, int slotDurationMinutes) {
    public AppointmentConfiguration {
        if (organizationId == null || branchId == null || providerUserId == null || consultationTypeId == null || dayOfWeek == null || startTime == null || endTime == null || !startTime.isBefore(endTime) || slotDurationMinutes < 5 || slotDurationMinutes > 480) throw new IllegalArgumentException("Invalid appointment configuration");
    }
}
