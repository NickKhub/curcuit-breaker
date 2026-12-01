package com.nickkhub.circuitbreaker;

import com.nickkhub.circuitbreaker.clients.Client;
import com.nickkhub.circuitbreaker.enums.State;
import com.nickkhub.circuitbreaker.exceptions.CircuitBreakerIsOpenException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class CircuitBreakerImpl implements CircuitBreaker {

    private State state;
    private Instant openStateTimestamp;
    private int openStateDurationInSeconds;
    private Client client;

    // todo: ensure thread safety here
    // todo: add unit tests for the functionality
    public void send(Object request) {
        if (State.OPEN.equals(state)) {
            boolean isStillOpen = Instant.now().isBefore(openStateTimestamp.plus(openStateDurationInSeconds, ChronoUnit.SECONDS));
            if (isStillOpen) {
                throw new CircuitBreakerIsOpenException("Circuit Breaker is open - request will be skipped");
            } else {
                this.state = State.CLOSED;
                sendToClient(request);
            }
        } else if (State.CLOSED.equals(state)) {
            sendToClient(request);
        }
    }

    public void sendToClient(Object request) {
        try {
            client.send(request);
            // add success result to a queue
        } catch (Exception e) {
            // add failed result to a queue and check should state be changed to OPEN or not
        }
    }
}
