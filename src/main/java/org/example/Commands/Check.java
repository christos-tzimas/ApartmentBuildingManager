package org.example.Commands;

import org.example.model.Expense;
import org.example.model.Flat;
import org.example.model.Payment;

import java.util.*;

// ConcreteClass = check

public class Check extends Command {
    // Payments
    // flatDoesntExist filename = payments.

    // private String isValidDate(String s, String fileName, int lineNumber) {
    //        try {
    //            LocalDate.parse(s, DateTimeFormatter.ofPattern("dd/MM/uuuu")
    //                    .withResolverStyle(ResolverStyle.STRICT));
    //            return "";   // σωστή ημερομηνία
    //        } catch (DateTimeParseException e) {
    //            return fileName + ":" + lineNumber + ": μη έγκυρη ημερομηνία " + s + "\n";
    //        }
    //    }
    public Check() {
    }

    @Override
    public void execute(List<Flat> flats, List<Expense> expenses, List<Payment> payments) {
        System.out.println("OK");
    }
}
