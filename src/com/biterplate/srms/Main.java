package com.biterplate.srms;

import com.biterplate.srms.billing.*;
import com.biterplate.srms.history.OrderHistoryLog;
import com.biterplate.srms.kitchen.*;
import com.biterplate.srms.model.*;
import com.biterplate.srms.observer.*;

import java.util.*;

public class Main {

    // ── Sample menu items ────────────────────────────────────────────────────
    private static final List<MenuItem> MENU = List.of(
            new Starter   ("Soup of the Day",      4.50, "Gluten"),
            new Starter   ("Garlic Bread",         3.00, "Gluten, Dairy"),
            new MainCourse("Classic Burger",       12.00,"Gluten, Dairy"),
            new MainCourse("Grilled Salmon",       15.50,"Fish"),
            new MainCourse("Veggie Pasta",         10.00,"Gluten, Dairy"),
            new Dessert   ("Chocolate Fondant",    6.00, "Gluten, Dairy, Eggs"),
            new Dessert   ("Sorbet",               4.50, "None"),
            new Beverage  ("Sparkling Water",      2.00, false),
            new Beverage  ("House Wine (glass)",   5.00, true)
    );

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║  BITEPLATE — Smart Restaurant MGMT   ║");
        System.out.println("╚══════════════════════════════════════╝");

        OrderHistoryLog historyLog = OrderHistoryLog.getInstance();
        Chef            chef       = new Chef("Marco");
        KitchenQueue    queue      = new KitchenQueue();
        Bill            bill       = new Bill();


        List<OrderObserver> observers = List.of(
                new WaiterNotifier("Ayasha"),
                new ManagerDashboard()
        );

        boolean running = true;
        while (running) {
            System.out.println("\n─── MAIN MENU ─────────────────────────");
            System.out.println("  1. Place a new order");
            System.out.println("  2. View kitchen queue status");
            System.out.println("  3. Undo last kitchen command");
            System.out.println("  4. View order history log");
            System.out.println("  5. Demo: switch pricing strategy");
            System.out.println("  0. Exit");
            System.out.print("Choice: ");

            String choice = SCANNER.nextLine().trim();
            switch (choice) {
                case "1" -> placeOrder(historyLog, chef, queue, bill, observers);
                case "2" -> System.out.printf("  Kitchen queue size: %d command(s) in history.%n", queue.size());
                case "3" -> queue.undoLast();
                case "4" -> historyLog.printAll();
                case "5" -> switchPricingDemo(bill);
                case "0" -> running = false;
                default  -> System.out.println("  Invalid choice — please enter 0–5.");
            }
        }
        System.out.println("\n  Goodbye! Total orders recorded: " + historyLog.count());
    }


    private static void placeOrder(
            OrderHistoryLog log, Chef chef, KitchenQueue queue,
            Bill bill, List<OrderObserver> observers) {


        int tableNumber = promptInt("  Enter table number (1-20): ", 1, 20);
        String staffId  = promptNonBlank("  Enter your staff ID: ");

        Order order = new Order(tableNumber, staffId);


        System.out.println("\n  ── MENU ──────────────────────────────");
        for (int i = 0; i < MENU.size(); i++) {
            System.out.printf("  %2d. %s%n", i + 1, MENU.get(i).describe());
        }


        System.out.println("  Enter item numbers (comma-separated, e.g. 1,3,3,7):");
        System.out.print("  > ");
        String[] parts = SCANNER.nextLine().trim().split(",");
        for (String p : parts) {
            try {
                int idx = Integer.parseInt(p.trim()) - 1;
                if (idx < 0 || idx >= MENU.size()) {
                    System.out.println("  Skipping invalid item number: " + (idx + 1));
                    continue;
                }
                // Check for existing line with same item, increase qty instead
                MenuItem chosen = MENU.get(idx);
                boolean found   = false;
                for (OrderItem oi : order.getItems()) {
                    // Items are immutable so we rebuild — simpler: just add new line
                }
                order.addItem(new OrderItem(chosen, 1));
            } catch (NumberFormatException e) {
                System.out.println("  Skipping invalid input: " + p.trim());
            }
        }

        if (order.getItems().isEmpty()) {
            System.out.println("  No valid items selected. Order cancelled.");
            return;
        }

        // ── COMMAND PATTERN — send to kitchen ────────────────────────────────
        System.out.println("\n  Sending order to kitchen...");
        Command prepCmd = new PrepareOrderCommand(chef, order);
        queue.run(prepCmd);

        // ── OBSERVER — notify listeners ───────────────────────────────────────
        observers.forEach(obs -> obs.onOrderUpdated(order));

        // ── SINGLETON — record in history ─────────────────────────────────────
        log.addOrder(order);
        System.out.printf("  Order #%d recorded in history log.%n", order.getId());

        // ── STRATEGY — generate bill ──────────────────────────────────────────
        bill.printBill(order);
    }

    // ── Feature: switch pricing strategy interactively ────────────────────────
    private static void switchPricingDemo(Bill bill) {
        System.out.println("\n  Select pricing strategy:");
        System.out.println("  1. Standard Pricing");
        System.out.println("  2. Happy Hour (20% off)");
        System.out.println("  3. Loyalty Card (10% off + free drink)");
        System.out.print("  Choice: ");
        String c = SCANNER.nextLine().trim();
        switch (c) {
            case "1" -> { bill.setStrategy(new StandardPricing());    System.out.println("  Strategy set: Standard."); }
            case "2" -> { bill.setStrategy(new HappyHourPricing());   System.out.println("  Strategy set: Happy Hour."); }
            case "3" -> { bill.setStrategy(new LoyaltyCardPricing()); System.out.println("  Strategy set: Loyalty Card."); }
            default  -> System.out.println("  Invalid choice. Strategy unchanged: " + bill.getStrategy().getDescription());
        }
    }

    // ── Input helpers (secure input validation) ────────────────────────────────
    private static int promptInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(SCANNER.nextLine().trim());
                if (v >= min && v <= max) return v;
                System.out.printf("  Please enter a number between %d and %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  Invalid number. Try again.");
            }
        }
    }

    private static String promptNonBlank(String prompt) {
        while (true) {
            System.out.print(prompt);
            String v = SCANNER.nextLine().trim();
            if (!v.isBlank()) return v;
            System.out.println("  This field cannot be empty.");
        }
    }
}
