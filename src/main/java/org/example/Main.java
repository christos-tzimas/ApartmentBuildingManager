package org.example;

import org.example.Commands.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Logger;


public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        String usage = "Usage: java -jar diaxeiristis.jar data "
                + "check | split yyyy-MM | statement yyyy-MM flatId | debts yyyy-MM";

        if (args.length < 2) {
            System.err.println(usage);
            return;
        }

        // 1. Ποια εντολή ζητήθηκε
        Command command = null;

        switch (args[1]) {
            case "check":
                if (args.length == 2) command = new Check();
                break;
            case "split":
                if (args.length == 3) {
                    String month = args[2];

                    if (!month.matches("\\d{4}-(0[1-9]|1[0-2])")) {
                        System.err.println("Ο μήνας πρέπει να έχει τη μορφή yyyy-MM: " + month);
                        return;
                    }

                    Path expenseFile = Path.of(args[0], "expenses", month + ".csv");
                    if (!Files.isRegularFile(expenseFile)) {
                        System.err.println("Δεν υπάρχει το αρχείο " + expenseFile);
                        return;
                    }

                    command = new Split(month);
                }
                break;
            case "statement":
                if (args.length == 4) {
                    if (!validMonth(args[0], args[2])) return;
                    command = new Statement(args[2], args[3]);
                }
                break;
            case "debts":
                //if (args.length == 3) command = new Debts(args[2]);
                break;
        }

        if (command == null) {
            System.err.println(usage);
            return;
        }

        // 2. Διάβασμα δεδομένων
        Path folder = Path.of(args[0]);
        if (!Files.isDirectory(folder)) {
            System.err.println("Δεν υπάρχει ο φάκελος δεδομένων: " + args[0]);
            return;
        }

        CSVReader reader = new CSVReader();
        Factory factory = new Factory();

        reader.readFlats(folder, factory);      // πρώτα τα διαμερίσματα
        reader.readAllExpenses(folder, factory);
        reader.readPayments(folder, factory);

        // 3. Έλεγχος και εκτέλεση
        new ValidatingCommand(command, reader.getErrors())
                .execute(factory.getFlats(), factory.getExpenses(), factory.getPayments());
    }

    private static boolean validMonth(String folder, String month) {
        if (!month.matches("\\d{4}-(0[1-9]|1[0-2])")) {
            System.err.println("Ο μήνας πρέπει να έχει τη μορφή yyyy-MM: " + month);
            return false;
        }
        if (!Files.isRegularFile(Path.of(folder, "expenses", month + ".csv"))) {
            System.err.println("Δεν υπάρχουν έξοδα για τον μήνα " + month);
            return false;
        }
        return true;
    }
}
