package com.orderflow.infrastructure.config;

import com.orderflow.application.port.in.GetSystemInfoUseCase;
import com.orderflow.application.service.SystemInfoService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Infrastructure wiring that exposes framework-free application services as Spring beans.
 */
@Configuration
public class ApplicationBeanConfig {

    @Bean
    public GetSystemInfoUseCase getSystemInfoUseCase(
            @Value("${spring.application.name:orderflow-ai}") String serviceName) {
        return new SystemInfoService(serviceName);
    }
}
