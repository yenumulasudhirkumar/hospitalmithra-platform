package com.hospitalmithra.platform.appointment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;

public class JdbcAppointmentConfigurationAdapter implements AppointmentConfigurationPort {
    private final JdbcTemplate jdbc;
    public JdbcAppointmentConfigurationAdapter(JdbcTemplate jdbc) { this.jdbc = jdbc; }
    private static String id() { return UUID.randomUUID().toString(); }
    private static Timestamp now() { return Timestamp.from(Instant.now()); }
    @Override @Transactional public String createDepartment(String org, ConfigurationResourceRequest r) {
        String id = id(), code = r.code().trim().toUpperCase(); Timestamp t = now();
        jdbc.update("INSERT INTO departments (id,organization_id,code,name,status,created_at,updated_at) VALUES (?,?,?,?,'ACTIVE',?,?)", id, org, code, r.name().trim(), t, t); return id;
    }
    @Override @Transactional public String createConsultationType(String org, ConfigurationResourceRequest r) {
        if (r.durationMinutes() == null) throw new IllegalArgumentException("durationMinutes is required");
        String id = id(), code = r.code().trim().toUpperCase(); Timestamp t = now();
        jdbc.update("INSERT INTO consultation_types (id,organization_id,code,name,duration_minutes,status,created_at,updated_at) VALUES (?,?,?,?,?,'ACTIVE',?,?)", id, org, code, r.name().trim(), r.durationMinutes(), t, t); return id;
    }
    @Override @Transactional public String createSchedule(String org, AppointmentConfigurationRequest r) {
        String id = id(); Timestamp t = now();
        Integer branchCount = jdbc.queryForObject("SELECT COUNT(*) FROM branches WHERE id=? AND organization_id=?", Integer.class, r.branchId(), org);
        if (branchCount == null || branchCount == 0) throw new IllegalArgumentException("Branch does not belong to organization");
        jdbc.update("INSERT INTO provider_schedules (id,organization_id,branch_id,user_id,department_id,consultation_type_id,day_of_week,start_time,end_time,slot_duration_minutes,status,created_at,updated_at) VALUES (?,?,?,?,?,?,?,?,?,?,'ACTIVE',?,?)",
                id, org, r.branchId(), r.providerUserId(), r.departmentId(), r.consultationTypeId(), r.dayOfWeek(), r.startTime(), r.endTime(), r.slotDurationMinutes(), t, t); return id;
    }
}
