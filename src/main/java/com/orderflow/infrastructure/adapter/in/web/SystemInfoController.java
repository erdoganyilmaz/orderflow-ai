package com.orderflow.infrastructure.adapter.in.web;

import com.orderflow.application.port.in.GetSystemInfoUseCase;
import com.orderflow.infrastructure.adapter.in.web.dto.SystemInfoResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Inbound REST adapter exposing system identity and health metadata.
 */
@RestController
@RequestMapping("/api/v1/system")
public class SystemInfoController {

    private final GetSystemInfoUseCase getSystemInfoUseCase;

    public SystemInfoController(GetSystemInfoUseCase getSystemInfoUseCase) {
        this.getSystemInfoUseCase = getSystemInfoUseCase;
    }

    @GetMapping("/info")
    public SystemInfoResponse getSystemInfo() {
        return SystemInfoResponse.from(getSystemInfoUseCase.getSystemInfo());
    }
}
