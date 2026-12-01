package com.nickkhub.circuitbreaker;

public interface CircuitBreaker {
    void send(Object request);
}
