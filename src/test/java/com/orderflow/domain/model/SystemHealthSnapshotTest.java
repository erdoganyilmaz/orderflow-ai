package com.orderflow.domain.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SystemHealthSnapshotTest {

    @Test
    void shouldCreateValidSnapshot() {
        SystemHealthSnapshot snapshot = new SystemHealthSnapshot(
                "orderflow-ai",
                "UP",
                "25.0.1",
                "hexagonal"
        );

        assertThat(snapshot.service()).isEqualTo("orderflow-ai");
        assertThat(snapshot.status()).isEqualTo("UP");
        assertThat(snapshot.javaVersion()).isEqualTo("25.0.1");
        assertThat(snapshot.architecture()).isEqualTo("hexagonal");
    }

    @Test
    void shouldRejectBlankService() {
        assertThatThrownBy(() -> new SystemHealthSnapshot("  ", "UP", "25", "hexagonal"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("service");
    }

    @Test
    void shouldRejectBlankStatus() {
        assertThatThrownBy(() -> new SystemHealthSnapshot("orderflow-ai", "", "25", "hexagonal"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("status");
    }
}
