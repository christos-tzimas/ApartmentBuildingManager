package org.example.model;

public class Share {
    private Expense expense;
    private long actualAmount;
    private long remainder;

    public Share(Expense expense,long actualAmount,long remainder) {
        this.expense = expense;
        this.actualAmount = actualAmount;
        this.remainder = remainder;
    }

    public long getActualAmount() {
        return actualAmount;
    }

    public void setActualAmount(long actualAmount) {
        this.actualAmount = actualAmount;
    }

    public long getRemainder() {
        return remainder;
    }

    public void setRemainder(long remainder) {
        this.remainder = remainder;
    }

    public Expense getExpense() {
        return expense;
    }

    public void setExpense(Expense expense) {
        this.expense = expense;
    }
    public void addCent() { actualAmount++; }
    public void negate() { actualAmount = -actualAmount; }

    @Override
    public String toString() {
        return "Share{" +
                "expense=" + expense +
                ", actualAmount=" + actualAmount +
                ", remainder=" + remainder +
                '}';
    }
}