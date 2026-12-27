package com.hospitalmithra.platform.authorization;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class AuthorizationPersistenceConfiguration {
    @Bean
    ActiveMembershipPort activeMembershipPort(JdbcTemplate jdbcTemplate) {
        return JdbcAuthorizationAdapters.memberships(jdbcTemplate);
    }

    @Bean
    BranchAccessPort branchAccessPort(JdbcTemplate jdbcTemplate) {
        return JdbcAuthorizationAdapters.branches(jdbcTemplate);
    }

    @Bean
    PermissionGrantPort permissionGrantPort(JdbcTemplate jdbcTemplate) {
        return JdbcAuthorizationAdapters.permissions(jdbcTemplate);
    }
}
