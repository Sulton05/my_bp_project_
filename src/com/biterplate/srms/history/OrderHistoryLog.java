package com.biterplate.srms.history;

import com.biterplate.srms.model.Order;
import com.biterplate.srms.model.OrderItem;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * SINGLETON PATTERN — one global order history log.
 * Thread-safe via double-checked locking.
 */
public class OrderHistoryLog {

    private static volatile OrderHistoryLog instance;
    private final List<Order> orders = new ArrayList<>();

    private OrderHistoryLog() {}

    /** Thread-safe lazy initialisation (double-checked locking). */
    public static OrderHistoryLog getInstance() {
        if (instance == null) {
            synchronized (OrderHistoryLog.class) {
                if (instance == null) {
                    instance = new OrderHistoryLog();
                }
            }
        }
        return instance;
    }

    public synchronized void addOrder(Order order) {
        if (order == null) throw new IllegalArgumentException("Cannot log a null order.");
        orders.add(order);
    }

    /** Returns unmodifiable view — callers cannot mutate the log. */
    public List<Order> getAllOrders() {
        return Collections.unmodifiableList(orders);
    }

    /** ITERATOR usage — retrieves orders within a date range. */
    public List<Order> getOrdersByDateRange(LocalDate from, LocalDate to) {
        return orders.stream()
                .filter(o -> {
                    LocalDate d = o.getTimestamp().toLocalDate();
                    return !d.isBefore(from) && !d.isAfter(to);
                })
                .collect(Collectors.toList());
    }

    /** Returns all orders for a specific table number. */
    public List<Order> getOrdersByTable(int tableNumber) {
        return orders.stream()
                .filter(o -> o.getTableNumber() == tableNumber)
                .collect(Collectors.toList());
    }

    /** Returns the most frequently ordered menu item name. */
    public Optional<String> getMostOrderedItem() {
        Map<String, Long> freq = new HashMap<>();
        for (Order o : orders) {
            for (OrderItem oi : o.getItems()) {
                freq.merge(oi.getItem().getName(), (long) oi.getQuantity(), Long::sum);
            }
        }
        return freq.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    public void printAll() {
        if (orders.isEmpty()) {
            System.out.println("  [History] No orders recorded.");
            return;
        }
        System.out.println("=".repeat(50));
        System.out.println("  ORDER HISTORY LOG");
        System.out.println("=".repeat(50));
        orders.forEach(o -> System.out.print(o));
        System.out.println("=".repeat(50));
    }

    public int count() { return orders.size(); }
}
