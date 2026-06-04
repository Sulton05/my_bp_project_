package com.biterplate.srms.kitchen;

/**
 * COMMAND PATTERN — interface.
 * Every kitchen action is encapsulated as a Command object.
 */
public interface Command {
    void execute();
    void undo();
    String description();
}
