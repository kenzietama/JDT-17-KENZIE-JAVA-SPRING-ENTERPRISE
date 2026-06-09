package com.indivaragroup.spring.enterprise.challenge.config;

import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "features")
@Validated
public record FeatureProperties(
        @NotNull Boolean attendance,
        @NotNull Boolean directSelling,
        @NotNull Boolean loyalty
) {

}
