package com.hospitalmithra.platform.membership;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
@Configuration public class MembershipPersistenceConfiguration {
    @Bean MembershipManagementPort membershipManagementPort(JdbcTemplate jdbcTemplate) { return new JdbcMembershipManagementAdapter(jdbcTemplate); }
}
