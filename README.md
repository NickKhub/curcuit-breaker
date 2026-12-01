# curcuit-breaker

Functional Requirements:
1) Circuit Breaker should have two possible states: OPEN and CLOSED.
2) When Circuit Breaker is OPEN it means it won't allow new requests to pass through.
3) When Circuit Breaker is CLOSED it means it will allow new requests to pass through.
4) State transition from CLOSED to OPEN should be triggered based on failed request percentage within configurable amount of time.
5) State transition from OPEN to CLOSED should be triggered based on configurable duration.

Non-functional Requirements:
1) Correctness in highly-concurrent environment. No deadlocks and race conditions.
2) Component should be able to process thousands requests per second.
3) Memory usage should be as low as possible
