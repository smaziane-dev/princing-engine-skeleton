package com.company.pricing.infrastructure.adapter.out.time;

import com.company.pricing.application.port.out.ClockPort;

import java.time.LocalDateTime;

public class SystemClockAdapter implements ClockPort {
    @Override
    public LocalDateTime now() {
        return LocalDateTime.now();
    }
}
