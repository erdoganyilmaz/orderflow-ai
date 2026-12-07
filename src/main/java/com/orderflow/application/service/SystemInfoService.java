package com.orderflow.application.service;

import com.orderflow.application.port.in.GetSystemInfoUseCase;
import com.orderflow.domain.model.SystemHealthSnapshot;

/**
 * Framework-free application service implementing {@link GetSystemInfoUseCase}.
 */
public class SystemInfoService implements GetSystemInfoUseCase {

    private final String serviceName;

    public SystemInfoService(String serviceName) {
        if (serviceName == null || serviceName.isBlank()) {
            throw new IllegalArgumentException("serviceName must not be blank");
        }
        this.serviceName = serviceName;
    }

    @Override
    public SystemHealthSnapshot getSystemInfo() {
        return new SystemHealthSnapshot(
                serviceName,
                "UP",
                Runtime.version().toString(),
                "hexagonal"
        );
    }
}
