package org.example.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class CustomMetrics {
 
    private final Counter requestCounter;
 
    public CustomMetrics(MeterRegistry registry) {
        this.requestCounter = registry.counter("custom.request.count");
    }
 
    public void handleRequest() {
        requestCounter.increment();
        // handle the request
    }
}