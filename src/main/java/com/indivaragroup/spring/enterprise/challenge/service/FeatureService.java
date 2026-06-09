package com.indivaragroup.spring.enterprise.challenge.service;

import com.indivaragroup.spring.enterprise.challenge.config.FeatureProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeatureService {

    private final FeatureProperties featureProperties;

    public boolean isAttendanceEnabled() {
        return featureProperties.attendance();
    }

    public boolean isDirectSellingEnabled() {
        return featureProperties.directSelling();
    }

    public boolean isLoyaltyEnabled() {
        return featureProperties.loyalty();
    }
}
