package com.company.pricing.application.port.out;

import java.time.LocalDateTime;

public interface ClockPort {
    LocalDateTime now();
}
