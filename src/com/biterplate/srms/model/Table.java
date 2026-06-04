package com.biterplate.srms.model;

/** Models the STATE pattern-ready table lifecycle. */
public class Table {
    public enum Status { FREE, RESERVED, OCCUPIED, AWAITING_BILL, CLEARED }

    private final int number;
    private final int seats;
    private Status status;

    public Table(int number, int seats) {
        this.number = number;
        this.seats  = seats;
        this.status = Status.FREE;
    }

    public void seat()         { status = Status.OCCUPIED; }
    public void awaitBill()    { status = Status.AWAITING_BILL; }
    public void clear()        { status = Status.CLEARED; status = Status.FREE; }

    public int getNumber()     { return number; }
    public int getSeats()      { return seats; }
    public Status getStatus()  { return status; }
    public boolean isFree()    { return status == Status.FREE; }

    @Override public String toString() {
        return String.format("Table %d (%d seats) [%s]", number, seats, status);
    }
}
