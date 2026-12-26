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

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication instanceof JwtAuthenticationToken jwtAuthenticationToken) {
                Jwt jwt = jwtAuthenticationToken.getToken();
                String subjectId = jwt.getSubject();
                String email = jwt.getClaimAsString("email");
                Boolean emailVerified = jwt.getClaimAsBoolean("email_verified");
                if (subjectId == null || subjectId.isBlank()
                        || email == null || email.isBlank()
                        || !Boolean.TRUE.equals(emailVerified)) {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN,
                            "Authenticated subject must have a stable identifier and verified email");
                    return;
                }
                TenantContext.setSubject(new AuthenticatedSubject(jwt.getIssuer().toString(), subjectId, email));
            }
            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}
