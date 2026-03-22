package com.esprit.voyagesaffaires.matching.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "com.esprit.voyagesaffaires.matching.service")
public class FeignConfig {
}
