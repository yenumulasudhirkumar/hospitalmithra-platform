package com.hospitalmithra.platform.appointment;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
@Configuration public class AppointmentConfigurationPersistenceConfiguration {
    @Bean AppointmentConfigurationPort appointmentConfigurationPort(JdbcTemplate jdbc) { return new JdbcAppointmentConfigurationAdapter(jdbc); }
}
