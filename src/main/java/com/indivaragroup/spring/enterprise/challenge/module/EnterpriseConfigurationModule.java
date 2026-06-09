package com.indivaragroup.spring.enterprise.challenge.module;

import com.indivaragroup.spring.enterprise.challenge.config.*;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({
        DatabaseProperties.class,
        MailProperties.class,
        CompanyProperties.class,
        FeatureProperties.class,
        SalesProperties.class
})
public class EnterpriseConfigurationModule {
}
