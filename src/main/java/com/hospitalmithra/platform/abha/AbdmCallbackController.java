package com.hospitalmithra.platform.abha;

import com.hospitalmithra.platform.audit.AuditOutcome;
import com.hospitalmithra.platform.audit.AuditService;
import com.hospitalmithra.platform.shared.web.PlatformRequestContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

/** Receives ABDM callbacks without treating the callback body as trusted clinical data. */
@RestController
@RequestMapping("/abdm")
public class AbdmCallbackController {
    private final AuditService audit;

    public AbdmCallbackController(AuditService audit) { this.audit = audit; }

    @PostMapping("/callback")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void receive(@RequestBody String body,
                        @RequestHeader(value = "X-Request-ID", required = false) String requestId) {
        String bodyRequestId = "unknown";
        String event = "received";
        audit.record(null, "abdm-gateway", "abdm.callback.received", "abdm_callback",
                firstNonBlank(requestId, bodyRequestId), PlatformRequestContextHolder.currentCorrelationId(),
                AuditOutcome.SUCCESS, Map.of("event", event));
    }

    private static String firstNonBlank(String first, String second) {
        return first != null && !first.isBlank() ? first : second;
    }
}
