package com.indivaragroup.spring.enterprise.challenge.config;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "mail")
@Validated
public record MailProperties(
        @NotNull Boolean enabled,
        String host,
        Integer port
) {
    @AssertTrue(message = "Host and port are mandatory and must be valid when mail is enabled.")
    public boolean isConfigurationValid() {
        if (!enabled) {
            return true;
        }

        boolean isHostValid = host != null && !host.isBlank();
        boolean isPortValid = port != null && port >= 1 && port <= 65535;

        return isHostValid && isPortValid;
    }
}
