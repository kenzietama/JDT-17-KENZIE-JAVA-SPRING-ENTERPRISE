package com.indivaragroup.spring.enterprise.challenge.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SalesPropertiesTest {

    @Autowired
    private SalesProperties salesProperties;

    @Test
    void SalesPropertiesTest() {
        salesProperties.init();
    }
}
