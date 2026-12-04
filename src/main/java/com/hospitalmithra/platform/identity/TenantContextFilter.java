package com.hospitalmithra.platform.identity;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.filter.OncePerRequestFilter;

public class TenantContextFilter extends OncePerRequestFilter {

    private final String organizationClaim;

    public TenantContextFilter(
            @Value("${hospitalmithra.security.organization-claim:organization_id}") String organizationClaim) {
        this.organizationClaim = organizationClaim;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication instanceof JwtAuthenticationToken jwtAuthenticationToken) {
                Jwt jwt = jwtAuthenticationToken.getToken();
                String organizationId = jwt.getClaimAsString(organizationClaim);
                if (organizationId == null || organizationId.isBlank()) {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN,
                            "Authenticated subject has no organization context");
                    return;
                }
                TenantContext.setOrganizationId(organizationId);
            }
            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}
