package org.example.Commands;

import org.example.model.Expense;
import org.example.model.Flat;
import org.example.model.Payment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Decorator = ValidatingCommand

public class ValidatingCommand extends Command {
    private final Command inner;
    private final String readErrors;

    public ValidatingCommand(Command inner, String readErrors) {
        this.inner = inner;
        this.readErrors = readErrors;
    }

    @Override
    public void execute(List<Flat> flats, List<Expense> expenses, List<Payment> payments) {
        String errors = readErrors + surpassMilimiters(flats);

        if (errors.isEmpty()) {
            inner.execute(flats, expenses, payments);   // προώθηση
        } else {
            System.err.print(errors);
        }
    }

    // Flats
    public String surpassMilimiters(List<Flat> flats) {
        int totalGeneralMilimeters = 0;
        int totalElevatorMilimeters = 0;
        int totalHeatMilimeters = 0;

        for (Flat flat : flats) {
            totalGeneralMilimeters += flat.getGeneralMilimeters().getValue();
            totalElevatorMilimeters += flat.getElevatorMilimeters().getValue();
            totalHeatMilimeters += flat.getHeatMilimeters().getValue();
        }

        String message = "";
        if (totalGeneralMilimeters != 1000) {
            message += "flats.csv: τα χιλιοστά γενικών έχουν άθροισμα " + totalGeneralMilimeters + "\n";
        }
        if (totalElevatorMilimeters != 1000) {
            message += "flats.csv: τα χιλιοστά ανελκυστήρα έχουν άθροισμα " + totalElevatorMilimeters + "\n";
        }
        if (totalHeatMilimeters != 1000) {
            message += "flats.csv: τα χιλιοστά θέρμανσης έχουν άθροισμα " + totalHeatMilimeters + "\n";
        }

        return message;
    }

    // Expenses
    public String flatDoesntExist(List<Flat> flats, List<Payment> payments) {
        int i = 2;
        int count;
        for (Payment payment : payments) {
            count = 0;
            String paymentID = payment.getApartment_id();
            for (Flat flat : flats) {
                if (paymentID.equals(flat.getId())) {
                    count++;   // υπάρχει το διαμερισμα
                }
            }
            if (count == 0) {
                return "payments.csv" + ":" + i + ": άγνωστο διαμέρισμα " + paymentID +"\n";
            }
            i++;
        }
        return "";
    }

    public String unknownKeyType(List<Expense> expenses) {
        String message = "";

        Map<String, Integer> lineNumbers = new HashMap<>();

        DateTimeFormatter inputFormatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        DateTimeFormatter fileFormatter =
                DateTimeFormatter.ofPattern("yyyy-MM");

        for (Expense expense : expenses) {

            LocalDate date = LocalDate.parse(
                    expense.getDate(), inputFormatter);

            String month = date.format(fileFormatter);

            int line = lineNumbers.getOrDefault(month, 2);

            lineNumbers.put(month, line + 1);

            String key = expense.getKey().getName();

            if (!key.equals("ΓΕΝΙΚΑ")
                    && !key.equals("ΑΝΕΛΚΥΣΤΗΡΑΣ")
                    && !key.equals("ΘΕΡΜΑΝΣΗ")
                    && !key.equals("ΙΣΟΠΟΣΑ")
                    && !key.startsWith("ΔΙΑΜΕΡΙΣΜΑ:")) {
                message += "expenses/" + month + ".csv:" + line + ": άγνωστο κλειδί " + key + "\n";
            }
        }

        return message;
    }
}
