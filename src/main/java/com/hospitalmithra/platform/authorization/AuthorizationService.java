package com.hospitalmithra.platform.authorization;

public class AuthorizationService {
    private final AuthorizationPolicyPipeline pipeline;

    public AuthorizationService(AuthorizationPolicyPipeline pipeline) { this.pipeline = pipeline; }
    public void require(AuthorizationContext context) { pipeline.require(context); }
    public PolicyDecision evaluate(AuthorizationContext context) { return pipeline.evaluate(context); }
}
