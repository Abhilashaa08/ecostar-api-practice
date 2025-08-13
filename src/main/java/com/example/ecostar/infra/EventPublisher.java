package com.example.ecostar.infra;

public interface EventPublisher {
    void publish(String topic, String key, Object value);
}
