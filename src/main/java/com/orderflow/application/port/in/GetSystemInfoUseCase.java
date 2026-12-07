package com.orderflow.application.port.in;

import com.orderflow.domain.model.SystemHealthSnapshot;

/**
 * Inbound port exposing runtime identity and architecture metadata.
 */
public interface GetSystemInfoUseCase {

    SystemHealthSnapshot getSystemInfo();
}
