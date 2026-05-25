package com.insurance.app.config;

import com.insurance.app.application.port.input.PaymentInputPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Slf4j
@Configuration
@EnableScheduling
@RequiredArgsConstructor
public class SchedulerConfig {

    private final PaymentInputPort paymentInputPort;

    @Scheduled(fixedDelay = 300000)
    public void checkExpiredPayments() {
        log.info("[SCHEDULER] Checking for expired pending payments...");
        try {
            paymentInputPort.processExpiredPayments();
        } catch (Exception e) {
            log.error("[SCHEDULER] Error processing expired payments", e);
        }
    }
}
