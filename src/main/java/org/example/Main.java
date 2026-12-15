package org.example;

import java.util.ArrayList;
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

        // Reading and store data from every file
        String flatsFile = "flats.csv";
        String paymentsFile = "payments.csv";
        String expensesDirectory = "expenses";

        CSVReader reader = new CSVReader();
        Factory factory = new Factory();

        try {
            processFile(reader, flatsFile, paymentsFile, expensesDirectory, factory);
        } catch (Exception e) {
            logger.log(Level.SEVERE,
                    "Error processing file: " + flatsFile, e);
        }

        String command = args[1];


        // Έλεγχος ορισμάτων ανάλογα με την εντολή
        switch (command) {
            case "check":
                if (args.length != 2) {
                    System.out.println("Usage: data check");
                    return;
                }
                break;
            case "split":
                if (args.length != 3) {
                    System.err.println("Usage: java -jar diaxeiristis.jar data split yyyy-mm");
                    return;
                }

                String month = args[2];
                System.out.println(month);

                Split split = new Split();
                List<Expense> monthlyExpenses = new ArrayList<>();

                split.createShares(factory.getFlats(), factory.getExpenses());
                split.distributeAllShares(factory.getFlats(), factory.getExpenses());

                int i = 0;
                for (Expense expense : factory.getExpenses()) {
                    split.setFlatOrder(new DescendingOrder(i));

                    if (expense.getDate().startsWith(month)) {
                        monthlyExpenses.add(expense);
                    }
                    split.showResults(factory.getFlats(),expense);
                    i++;
                }
                break;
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
            }

        }

        private static void processFile (CSVReader reader, String flatsFile, String paymentsFile, String
        expensesDirectory, Factory factory) throws Exception {
            // Ανάγνωση αρχείων
            reader.readFlats(flatsFile, factory);
            reader.readPayments(paymentsFile, factory);
            reader.readExpensesDirectory(expensesDirectory, factory);

            List<Flat> flats = factory.getFlats();
            List<Payment> payments = factory.getPayments();
            List<Expense> expenses = factory.getExpenses();

            /// Εμφάνιση διαμερισμάτων
            //for (Flat flat : flats) {
            // System.out.println(flat);
            // }
            //
            /// Εμφανιση payments
            // for (Payment payment : payments) {
            //   System.out.println(payment);
            // }
            //  // Εμφανιση expenses
            //  for (Expense expense : expenses) {
            //     System.out.println(expense);
            //    }
        }
    }
