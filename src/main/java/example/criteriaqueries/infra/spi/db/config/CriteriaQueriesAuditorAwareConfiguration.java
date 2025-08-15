package example.criteriaqueries.infra.spi.db.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing
public class CriteriaQueriesAuditorAwareConfiguration {

    @Bean
    public AuditorAware<String> criteriaQueriesAuditorAware() {
        return new CriteriaQueriesAuditorAware();
    }
}
