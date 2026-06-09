package com.indivaragroup.spring.enterprise.challenge.config;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix="sales.route")
@Validated
public record SalesProperties(
        @NotNull @Min(50) @Max(500) Integer maxOutletPerRoute
) {
    public void init() {
        System.out.println(maxOutletPerRoute);
    }
}
