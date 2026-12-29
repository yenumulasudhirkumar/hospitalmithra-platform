package com.hospitalmithra.platform.abha;
import com.hospitalmithra.platform.identity.TenantContext;
import com.hospitalmithra.platform.shared.web.PlatformRequestContextHolder;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/organizations/{organizationId}/patients/{patientId}/abha")
public class AbhaController {
    private final AbhaService service;
    public AbhaController(AbhaService service) { this.service=service; }
    @PostMapping("/verify")
    AbhaVerificationResult verify(@PathVariable String organizationId, @PathVariable String patientId, @Valid @RequestBody AbhaVerificationRequest request) {
        if (!patientId.equals(request.patientId())) throw new IllegalArgumentException("Patient path and request do not match");
        return service.verifyAndLink(organizationId, TenantContext.requireSubject(), request, PlatformRequestContextHolder.currentCorrelationId());
    }
}
