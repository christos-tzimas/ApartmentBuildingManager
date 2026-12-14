package org.example;

import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println(
                    "Usage: java -jar diaxeiristis.jar data check | " +
                            "data split yyyy-MM | " +
                            "data statement yyyy-MM flatId | " +
                            "data debts yyyy-MM"
            );
            return;
        }

        String flatsFile = "flats.csv";
        String paymentsFile = "payments.csv";
        String expensesDirectory = "expenses";

        String command = args[1];

        String month = null;
        String flatId = null;

        // Έλεγχος ορισμάτων ανάλογα με την εντολή
        // switch (command) {
        //
        //            case "check":
        //                if (args.length != 2) {
        //                    System.out.println("Usage: data check");
        //                    return;
        //                }
        //                break;
        //
        //            case "split":
        //                if (args.length != 3) {
        //                    System.out.println("Usage: data split yyyy-MM");
        //                    return;
        //                }
        //                month = args[2];
        //                break;
        //
        //            case "statement":
        //                if (args.length != 4) {
        //                    System.out.println("Usage: data statement yyyy-MM flatId");
        //                    return;
        //                }
        //                month = args[2];
        //                flatId = args[3];
        //                break;
        //
        //            case "debts":
        //                if (args.length != 3) {
        //                    System.out.println("Usage: data debts yyyy-MM");
        //                    return;
        //                }
        //                month = args[2];
        //                break;
        //
        //            default:
        //                System.out.println("Unknown command: " + command);
        //                return;
        //        }

        CSVReader reader = new CSVReader();
        Factory factory = new Factory();

        try {
            processFile(reader, flatsFile, paymentsFile, expensesDirectory,command, month, flatId, factory);
        } catch (Exception e) {
            logger.log(Level.SEVERE,
                    "Error processing file: " + flatsFile, e);
        }
    }

    private static void processFile(
            CSVReader reader,
            String flatsFile,
            String paymentsFile,
            String expensesDirectory,
            String command,
            String month,
            String flatId, Factory factory) throws Exception {

        // Ανάγνωση αρχείων
        reader.readFlats(flatsFile, factory);
        reader.readPayments(paymentsFile, factory);
        reader.readExpensesDirectory(expensesDirectory, factory);

        Map<String, Flat> flats = factory.getFlats();
        List<Payment> payments = factory.getPayments();
        List<Expense> expenses = factory.getExpenses();


        switch (command) {
            case "check":
                // TODO: Έλεγχος δεδομένων
                System.out.println("Checking flats...");
                break;
            case "split":
                // TODO: Κατανομή εξόδων
                System.out.println("Splitting for " + month);
                break;
            case "statement":
                // TODO: Κατάσταση διαμερίσματος
                System.out.println(
                        "Statement for " + flatId + " - " + month);
                break;
            case "debts":
                // TODO: Υπολογισμός οφειλών
                System.out.println("Debts for " + month);
                break;
        }

        // Εμφάνιση διαμερισμάτων
        for (Flat flat : flats.values()) {
            System.out.println(flat);
        }

        // Εμφανιση payments
        for (Payment payment : payments) {
            System.out.println(payment);
        }
        // Εμφανιση expenses
        for (Expense expense: expenses) {
            System.out.println(expense);
        }

    }
}
