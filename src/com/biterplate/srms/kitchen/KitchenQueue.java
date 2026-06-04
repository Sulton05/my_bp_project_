package com.biterplate.srms.kitchen;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * COMMAND PATTERN — Invoker.
 * Stores executed commands in a history stack to support undo.
 */
public class KitchenQueue {
    private final Deque<Command> history = new ArrayDeque<>();

    public void run(Command cmd) {
        if (cmd == null) throw new IllegalArgumentException("Command cannot be null.");
        cmd.execute();
        history.push(cmd);
        System.out.printf("  [Queue] Command queued: %s%n", cmd.description());
    }

    public void undoLast() {
        if (history.isEmpty()) {
            System.out.println("  [Queue] Nothing to undo.");
            return;
        }
        Command last = history.pop();
        last.undo();
        System.out.printf("  [Queue] Undid: %s%n", last.description());
    }

    public int size() { return history.size(); }
}
