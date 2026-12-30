package com.hospitalmithra.platform.abha;

import com.hospitalmithra.platform.audit.AuditOutcome;
import com.hospitalmithra.platform.audit.AuditService;
import com.hospitalmithra.platform.shared.web.PlatformRequestContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/** Protected operational check for the ABDM gateway session exchange. */
@RestController
@RequestMapping("/api/v1/abdm/session")
public class AbdmSessionDiagnosticController {
    private final AbdmGatewaySessionClient sessionClient;
    private final AuditService audit;

    public AbdmSessionDiagnosticController(AbdmGatewaySessionClient sessionClient, AuditService audit) {
        this.sessionClient = sessionClient;
        this.audit = audit;
    }

    @GetMapping("/check")
    public ResponseEntity<SessionCheckResponse> check() {
        try {
            String token = sessionClient.createSession();
            boolean tokenAcquired = token != null && !token.isBlank();
            audit.record(null, "abdm-gateway", "abdm.session.check", "abdm_session",
                    "gateway", PlatformRequestContextHolder.currentCorrelationId(),
                    tokenAcquired ? AuditOutcome.SUCCESS : AuditOutcome.FAILURE,
                    Map.of("tokenAcquired", Boolean.toString(tokenAcquired)));
            SessionCheckResponse response = new SessionCheckResponse(tokenAcquired, HttpStatus.OK.value(),
                    tokenAcquired ? "ABDM gateway session established" : "ABDM gateway session was not established");
            return ResponseEntity.ok(response);
        } catch (RuntimeException exception) {
            audit.record(null, "abdm-gateway", "abdm.session.check", "abdm_session",
                    "gateway", PlatformRequestContextHolder.currentCorrelationId(), AuditOutcome.FAILURE,
                    Map.of("errorType", exception.getClass().getSimpleName()));
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(new SessionCheckResponse(false,
                    HttpStatus.BAD_GATEWAY.value(), "ABDM gateway session could not be established"));
        }
    }

    public record SessionCheckResponse(boolean connected, int httpStatus, String message) {}
}
