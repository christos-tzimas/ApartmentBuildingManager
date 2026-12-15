package org.example;

public class Share {
    private long amount;
    private long remainder;

    public Share(long amount, long remainder) {
        this.amount = amount;
        this.remainder = remainder;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }
    public long getRemainder() {
        return remainder;
    }

    public void setRemainder(long remainder) {
        this.remainder = remainder;
    }
}