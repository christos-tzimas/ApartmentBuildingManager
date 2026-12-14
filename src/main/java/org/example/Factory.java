package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Factory {
    private Map<String ,Flat> flats = new HashMap<>();
    private List<Payment> payments = new ArrayList<>();
    private List<Expense> expenses = new ArrayList<>();

    public Flat getOrCreateFlat(String id, Integer floor, Person owner, Person renter, Milimeters general, Milimeters elevator, Milimeters heat) {
        if (flats.containsKey(id)) {
            return flats.get(id);
        }
        Flat flat = new Flat(id, floor, owner, renter, general, elevator, heat);
        flats.put(id, flat);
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

    public Map<String, Flat> getFlats() { return flats; }
    public List<Payment> getPayments() { return payments; }
    public List<Expense> getExpenses() { return expenses; }

}
