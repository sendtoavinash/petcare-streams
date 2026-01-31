package com.avinash.petcare.cache;

import com.avinash.petcare.integration.AccountResponse;
import com.avinash.petcare.integration.SalesforceClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CacheService {

    private final SalesforceClient salesforceClient;

    @Cacheable(value = "user_profile", key = "#userId")
    public AccountResponse getUserProfile(String userId) {
        log.info("Cache miss - fetching from Salesforce for user: {}", userId);
        return salesforceClient.getAccount(userId);
    }

    @CacheEvict(value = "user_profile", key = "#userId")
    public void invalidateUserProfile(String userId) {
        log.info("Invalidating cache for user: {}", userId);
    }
}
