package com.orderflow.domain.model;

/**
 * Pure domain snapshot describing the running service identity and architectural style.
 */
public record SystemHealthSnapshot(
        String service,
        String status,
        String javaVersion,
        String architecture
) {
    public SystemHealthSnapshot {
        service = requireNonBlank(service, "service");
        status = requireNonBlank(status, "status");
        javaVersion = requireNonBlank(javaVersion, "javaVersion");
        architecture = requireNonBlank(architecture, "architecture");
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value;
    }
}
