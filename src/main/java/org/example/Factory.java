package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Factory {
    private List<Flat> flats = new ArrayList<>();
    private List<Payment> payments = new ArrayList<>();
    private List<Expense> expenses = new ArrayList<>();

    public Flat createFlat(String id, Integer floor, Person owner, Person renter,
                           Milimeters generalMilimeters, Milimeters elevatorMilimeters,
                           Milimeters heatMilimeters, List<Share> initialShares) {

        // Checks if the flat already exists
        for (Flat flat : flats) {
            if (flat.getId().equals(id)) {
                return flat;
            }
        }
        Flat flat = new Flat(id, floor, owner, renter,
                generalMilimeters, elevatorMilimeters,
                heatMilimeters, initialShares);

        flats.add(flat);
        return flat;
    }

    public Payment createPayment(String date, String apartment_id, Double cost) {
        // Checks if the expense already exists
        for (Payment payment : payments) {
            if (payment.getDate().equals(date)
                    && payment.getApartment_id().equals(apartment_id)
                    && payment.getCost().equals(cost)) {
                return payment;
            }
        }
        Payment payment = new Payment(date, apartment_id, cost);
        payments.add(payment);
        return payment;
    }

    public Expense createExpense(String date, String description, Double cost, Key key, Person personWhoPays) {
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
