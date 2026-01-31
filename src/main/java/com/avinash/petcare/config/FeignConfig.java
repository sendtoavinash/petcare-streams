package com.avinash.petcare.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "com.avinash.petcare.integration")
public class FeignConfig {
}
