package com.hospitalmithra.platform.abha;

import com.fasterxml.jackson.databind.JsonNode;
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
    public void receive(@RequestBody JsonNode body,
                        @RequestHeader(value = "X-Request-ID", required = false) String requestId) {
        String bodyRequestId = text(body, "requestId");
        String event = text(body, "event");
        audit.record(null, "abdm-gateway", "abdm.callback.received", "abdm_callback",
                firstNonBlank(requestId, bodyRequestId), PlatformRequestContextHolder.currentCorrelationId(),
                AuditOutcome.SUCCESS, Map.of("event", event));
    }

    private static String text(JsonNode body, String field) {
        JsonNode value = body == null ? null : body.get(field);
        return value == null || !value.isValueNode() ? "unknown" : value.asText();
    }

    private static String firstNonBlank(String first, String second) {
        return first != null && !first.isBlank() ? first : second;
    }
}
