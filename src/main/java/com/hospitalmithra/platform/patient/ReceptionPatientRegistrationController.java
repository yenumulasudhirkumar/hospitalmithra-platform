package com.hospitalmithra.platform.patient;

import com.hospitalmithra.platform.authorization.*;
import com.hospitalmithra.platform.identity.TenantContext;
import com.hospitalmithra.platform.shared.web.PlatformRequestContextHolder;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/organizations/{organizationId}/patients")
public class ReceptionPatientRegistrationController {
    private final AuthorizationService authorization;
    private final ReceptionPatientRegistrationService service;
    public ReceptionPatientRegistrationController(AuthorizationService authorization, ReceptionPatientRegistrationService service) { this.authorization = authorization; this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    ReceptionPatientRegistrationResult register(@PathVariable String organizationId, @Valid @RequestBody ReceptionPatientRegistrationRequest request) {
        var subject = TenantContext.requireSubject();
        authorization.require(new AuthorizationContext(subject, organizationId, request.branchId(), "patient", null, "patient:register"));
        return service.register(organizationId, subject.subjectId(), request, PlatformRequestContextHolder.currentCorrelationId());
    }
}
