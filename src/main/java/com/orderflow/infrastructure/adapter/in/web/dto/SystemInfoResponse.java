package com.orderflow.infrastructure.adapter.in.web.dto;

import com.orderflow.domain.model.SystemHealthSnapshot;

/**
 * REST response DTO decoupled from the domain model.
 */
public record SystemInfoResponse(
        String service,
        String status,
        String javaVersion,
        String architecture
) {
    public static SystemInfoResponse from(SystemHealthSnapshot snapshot) {
        return new SystemInfoResponse(
                snapshot.service(),
                snapshot.status(),
                snapshot.javaVersion(),
                snapshot.architecture()
        );
    }
}
