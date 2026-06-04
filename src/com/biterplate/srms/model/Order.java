package com.biterplate.srms.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Represents a customer order. Uses ENCAPSULATION to protect items list. */
public class Order {
    private static int nextId = 1;

    private final int id;
    private final int tableNumber;
    private final String staffId;
    private final LocalDateTime timestamp;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderStatus status;

    public Order(int tableNumber, String staffId) {
        if (tableNumber <= 0) throw new IllegalArgumentException("Table number must be positive.");
        if (staffId == null || staffId.isBlank()) throw new IllegalArgumentException("Staff ID required.");
        this.id          = nextId++;
        this.tableNumber = tableNumber;
        this.staffId     = staffId;
        this.timestamp   = LocalDateTime.now();
        this.status      = OrderStatus.PENDING;
    }

    public void addItem(OrderItem item) {
        if (item == null) throw new IllegalArgumentException("Cannot add null item.");
        items.add(item);
    }

    public double calculateSubtotal() {
        return items.stream().mapToDouble(OrderItem::getLineTotal).sum();
    }

    public List<OrderItem> getItems()     { return Collections.unmodifiableList(items); }
    public int getId()                    { return id; }
    public int getTableNumber()           { return tableNumber; }
    public String getStaffId()            { return staffId; }
    public LocalDateTime getTimestamp()   { return timestamp; }
    public OrderStatus getStatus()        { return status; }
    public void setStatus(OrderStatus s)  { this.status = s; }

    public String getTimestampStr() {
        return timestamp.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Order #%d | Table %d | Staff: %s | %s | Status: %s%n",
                id, tableNumber, staffId, getTimestampStr(), status));
        items.forEach(i -> sb.append(i).append("%n".formatted()));
        sb.append(String.format("  Subtotal: GBP%.2f%n", calculateSubtotal()));
        return sb.toString();
    }
}
