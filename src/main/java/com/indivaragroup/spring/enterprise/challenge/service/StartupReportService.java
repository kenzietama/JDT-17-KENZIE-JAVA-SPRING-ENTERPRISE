package com.indivaragroup.spring.enterprise.challenge.service;

import com.indivaragroup.spring.enterprise.challenge.config.CompanyProperties;
import com.indivaragroup.spring.enterprise.challenge.config.DatabaseProperties;
import com.indivaragroup.spring.enterprise.challenge.config.MailProperties;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class StartupReportService {
    public final ResourceLoaderService resourceLoaderService;
    public final CompanyProperties companyProperties;
    public final DatabaseProperties databaseProperties;
    public final FeatureService featureService;
    public final MailProperties mailProperties;
    public final Environment environment;

    @PostConstruct
    public void report() throws IOException {
        String activeEnvironment = environment.getActiveProfiles().length > 0 ? environment.getActiveProfiles()[0].toUpperCase() : "DEV";

        System.out.printf(
                resourceLoaderService.getReportTemplate(),
                activeEnvironment,
                companyProperties.name(),
                companyProperties.timezone(),
                featureService.isAttendanceEnabled() ? "ENABLED" : "DISABLED",
                featureService.isDirectSellingEnabled() ? "ENABLED" : "DISABLED",
                featureService.isLoyaltyEnabled() ? "ENABLED" : "DISABLED",
                mailProperties.enabled() ? "ENABLED" : "DISABLED"
        );
        System.out.println();

        System.out.println("DB Password :" + maskPassword(databaseProperties.password()));
    }

    private String maskPassword(String password) {
        if (password == null || password.isBlank()) {
            return "NOT_SET";
        }
         return "*".repeat(password.length());
    }
}
