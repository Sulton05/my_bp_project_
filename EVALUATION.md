# EVALUATION.md — Design Pattern Trade-off Analysis

## Were the three patterns the best fit?

**Command (Kitchen Queue)** is a strong fit. The restaurant domain naturally maps to
commands: discrete, reversible actions (prepare, cancel, expedite). The undo capability
is essential — a waiter must be able to cancel a freshly sent order before preparation
begins. An alternative would be a simple method call with a status flag, but that would
not support undo without storing additional state elsewhere. The Command pattern
encapsulates both the action and its reversal cleanly.

**Singleton (Order History Log)** is appropriate for a single-location prototype.
The global, guaranteed-single instance ensures all subsystems write to the same audit
log, which is critical for management reporting. However, the pattern has known
weaknesses (see below).

**Strategy (Pricing Engine)** is the textbook fit for this problem. Pricing rules are
volatile — they change seasonally, by time of day, and by customer tier. Strategy
lets the `Bill` class remain closed for modification while new pricing algorithms
are added by implementing `PricingStrategy`. An alternative is an `if-else` chain
inside `Bill`, but that violates the Open/Closed Principle and becomes unmaintainable
as pricing modes multiply.

---

## Singleton Trade-offs: Testability and Thread Safety

**Testability:** The Singleton's private constructor prevents tests from creating a
clean instance for each test case. This means tests may see state from previous tests,
causing false positives or failures depending on test order. The standard mitigation
is to expose a package-private `resetForTesting()` method, or to extract an
`OrderHistoryRepository` interface and inject it — making the Singleton an
implementation detail rather than a hard dependency.

**Thread Safety:** The current implementation uses double-checked locking with a
`volatile` field, which is correct for Java 5+ (the Java Memory Model guarantees that
reads of `volatile` fields see the most recent write). The `addOrder` method is
`synchronized` to prevent race conditions when multiple waitstaff submit orders
simultaneously. A more modern alternative is an `enum` Singleton, which the JVM
guarantees to initialise only once and is inherently thread-safe.

---

## Scaling to 50 Restaurants

If BitePlate expands to a chain of 50 restaurants sharing one central database, the
following decisions would need to change:

1. **Singleton** — the in-memory `OrderHistoryLog` cannot be shared across JVM
   instances (i.e. across 50 separate servers). It would need to be replaced with a
   repository pattern backed by a relational database (e.g. PostgreSQL), with the
   Singleton becoming a connection pool or service reference rather than a data store.

2. **Command** — kitchen commands are currently in-memory. In a distributed system they
   would need to be serialised onto a message queue (e.g. RabbitMQ or Kafka) so that a
   kitchen tablet at branch B can receive commands sent from a waiter's device at the
   same branch, even if the central server is temporarily unavailable.

3. **Strategy** — the pricing strategies would need to read their parameters (discount
   percentages, time windows) from a central configuration service rather than hardcoded
   constants, so head office can update pricing for all branches simultaneously without
   redeployment.

The core class hierarchy (MenuItem, Order, Bill) would remain unchanged — this is the
value of OOP abstraction.
