package org.example.Commands;

import org.example.model.Expense;
import org.example.model.Flat;
import org.example.model.Payment;

import java.util.List;

// Component = Command
// operation() = execute()

public abstract class Command {
    public abstract void execute(List<Flat> flats, List<Expense> expenses, List<Payment> payments);
}
