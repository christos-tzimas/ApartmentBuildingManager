package org.example;

import org.example.model.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Factory {
    private List<Flat>    flats = new ArrayList<>();
    private List<Payment> payments = new ArrayList<>();
    private List<Expense> expenses = new ArrayList<>();

    public Flat createFlat(String id, Integer floor, Person owner, Person renter,
                           Milimeters generalMilimeters, Milimeters elevatorMilimeters,
                           Milimeters heatMilimeters) {

        // Checks if the flat already exists
        for (Flat flat : flats) {
            if (flat.getId().equals(id)) {
                return flat;
            }
        }
        Flat flat = new Flat(id, floor, owner, renter,
                generalMilimeters, elevatorMilimeters,
                heatMilimeters);

        flats.add(flat);
        return flat;
    }

    public Payment createPayment(LocalDate date, String apartment_id, long cost) {
        Payment payment = new Payment(date, apartment_id, cost);
        payments.add(payment);
        return payment;
    }

    public Expense createExpense(String date, String description, Long cost, Key key, String personWhoPays) {
        // Checks if the expense already exists
        for (Expense expense : expenses) {
            if (expense.getDate().equals(date)
                    && expense.getDescription().equals(description)
                    && expense.getCost().equals(cost)
                    && expense.getKey().equals(key)
                    && expense.getPersonWhoPays().equals(personWhoPays)) {

                return expense;
            }
        }
        Expense expense = new Expense(date, description, cost, key, personWhoPays);
        expenses.add(expense);
        return expense;
    }

    public List<Flat> getFlats() { return flats; }
    public List<Payment> getPayments() { return payments; }
    public List<Expense> getExpenses() { return expenses; }

}
