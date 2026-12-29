package com.hospitalmithra.platform.appointment;
import java.time.Instant;
import java.util.List;
public interface AppointmentSlotPort { List<AppointmentSlot> findAvailable(String organizationId, String branchId, Instant from, Instant to); }
