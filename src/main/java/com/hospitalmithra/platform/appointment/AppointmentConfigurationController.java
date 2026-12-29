package com.hospitalmithra.platform.appointment;
import com.hospitalmithra.platform.audit.*;
import com.hospitalmithra.platform.authorization.*;
import com.hospitalmithra.platform.identity.TenantContext;
import com.hospitalmithra.platform.shared.web.PlatformRequestContextHolder;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/v1/organizations/{organizationId}/configuration")
public class AppointmentConfigurationController {
    private final AuthorizationService auth; private final AppointmentConfigurationPort config; private final AuditService audit;
    public AppointmentConfigurationController(AuthorizationService auth, AppointmentConfigurationPort config, AuditService audit) { this.auth=auth; this.config=config; this.audit=audit; }
    @PostMapping("/departments") @ResponseStatus(HttpStatus.CREATED)
    String department(@PathVariable String organizationId, @Valid @RequestBody ConfigurationResourceRequest r) { return create(organizationId, "department", () -> config.createDepartment(organizationId,r), Map.of("code",r.code())); }
    @PostMapping("/consultation-types") @ResponseStatus(HttpStatus.CREATED)
    String consultationType(@PathVariable String organizationId, @Valid @RequestBody ConfigurationResourceRequest r) { return create(organizationId, "consultation_type", () -> config.createConsultationType(organizationId,r), Map.of("code",r.code())); }
    @PostMapping("/schedules") @ResponseStatus(HttpStatus.CREATED)
    String schedule(@PathVariable String organizationId, @Valid @RequestBody AppointmentConfigurationRequest r) { return create(organizationId, "provider_schedule", () -> config.createSchedule(organizationId,r), Map.of("branch_id",r.branchId(),"provider_user_id",r.providerUserId())); }
    private String create(String org, String type, java.util.function.Supplier<String> operation, Map<String,String> metadata) {
        var subject=TenantContext.requireSubject(); auth.require(new AuthorizationContext(subject,org,null,"configuration",null,"organization:manage_configuration"));
        String id=operation.get(); audit.record(org,subject.subjectId(),"configuration.create",type,id,PlatformRequestContextHolder.currentCorrelationId(),AuditOutcome.SUCCESS,metadata); return id;
    }
}
