package com.example.ecostar.infra;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class InMemoryEventPublisher implements EventPublisher {
    private static final Logger log = LoggerFactory.getLogger(InMemoryEventPublisher.class);
    @Override
    public void publish(String topic, String key, Object value) {
        log.info("[event] topic={} key={} value={}", topic, key, value);
    }
}
