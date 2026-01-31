package com.avinash.petcare.integration;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "salesforce-client", url = "${salesforce.api.url}")
public interface SalesforceClient {

    @GetMapping("/services/data/v58.0/sobjects/Account/{id}")
    AccountResponse getAccount(@PathVariable String id);
}
