package rw.ac.rca.blooddonation.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing
public class JpaAuditingConfig {
    // This enables automatic population of @CreatedDate and @LastModifiedDate fields
}
