# BitePlate — Smart Restaurant Management System

## Language & IDE Choice

**Language:** Java 17  
**IDE:** IntelliJ IDEA Community Edition

Java was chosen because it is a statically-typed, object-oriented language with
strong support for design patterns, generics, and concurrent programming. Its
`synchronized` keyword and `volatile` keyword make thread-safe Singleton
implementation straightforward. The JVM ecosystem also offers extensive tooling
for profiling and scaling, which is important given BitePlate's future growth
towards a 50-restaurant chain.

---

## Project Structure

```
src/com/biterplate/srms/
  model/          — MenuItem (abstract), Starter, MainCourse, Dessert, Beverage,
                    Order, OrderItem, OrderStatus, Table
  billing/        — PricingStrategy (interface), StandardPricing,
                    HappyHourPricing, LoyaltyCardPricing, Bill
  kitchen/        — Command (interface), Chef, PrepareOrderCommand,
                    CancelOrderCommand, KitchenQueue
  history/        — OrderHistoryLog (Singleton)
  observer/       — OrderObserver (interface), WaiterNotifier, ManagerDashboard
  Main.java       — entry point / console UI
```

---

## How to Compile & Run

```bash
# From the project root (where src/ lives):
find src -name "*.java" > sources.txt
javac -d out @sources.txt
java -cp out com.biterplate.srms.Main
```

Requires Java 17 or higher (`java -version` to check).

---

## Design Patterns Implemented

| Pattern   | Classes                                               |
|-----------|-------------------------------------------------------|
| Command   | `Command`, `PrepareOrderCommand`, `CancelOrderCommand`, `KitchenQueue`, `Chef` |
| Singleton | `OrderHistoryLog`                                     |
| Strategy  | `PricingStrategy`, `StandardPricing`, `HappyHourPricing`, `LoyaltyCardPricing`, `Bill` |
| Observer  | `OrderObserver`, `WaiterNotifier`, `ManagerDashboard` |

---

## Coherent Flow (all three required patterns together)

1. Waiter places order → `PrepareOrderCommand` created and run via `KitchenQueue` (**Command**)  
2. `Bill.printBill()` applies the active `PricingStrategy` to calculate the total (**Strategy**)  
3. Confirmed order is appended to `OrderHistoryLog.getInstance()` (**Singleton**)

---

## Secure Coding Practices Applied

- All user inputs validated with `promptInt` and `promptNonBlank` helper methods  
- Constructors throw `IllegalArgumentException` for invalid values  
- No hardcoded credentials or sensitive data  
- `OrderHistoryLog` returns unmodifiable list — callers cannot mutate history  
- Exception handling in item-number parsing loop prevents crashes on bad input  
