package com.indivaragroup.spring.enterprise.challenge.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class StartupReportServiceTest {
    @Autowired
    private StartupReportService startupReportService;

    @Test
    void StartupReportServiceTest() throws Exception {
        startupReportService.report();
    }
}
