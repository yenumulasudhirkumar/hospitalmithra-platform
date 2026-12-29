package com.hospitalmithra.platform.appointment;
public interface AppointmentConfigurationPort {
    String createDepartment(String organizationId, ConfigurationResourceRequest request);
    String createConsultationType(String organizationId, ConfigurationResourceRequest request);
    String createSchedule(String organizationId, AppointmentConfigurationRequest request);
}
