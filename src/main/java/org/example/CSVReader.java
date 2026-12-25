package org.example;

import org.example.model.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CSVReader {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private String errors = "";

    public String getErrors() { return errors; }

    public void readFlats(Path folder, Factory factory) {
        List<String> lines = readLines(folder, "flats.csv");
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] d = line.split(";", -1);
            String prefix = "flats.csv:" + (i + 1) + ": ";

            if (d.length != 7) {
                errors += prefix + "λάθος αριθμός πεδίων\n";
            } else if (flatExists(d[0], factory)) {
                errors += prefix + "διπλός κωδικός διαμερίσματος " + d[0] + "\n";
            } else if (!d[1].matches("-?\\d{1,3}") || !d[4].matches("\\d{1,4}")
                    || !d[5].matches("\\d{1,4}") || !d[6].matches("\\d{1,4}")) {
                errors += prefix + "μη έγκυρος όροφος\n";
            } else {
                factory.createFlat(d[0], Integer.parseInt(d[1]), new Owner(d[2]),
                        d[3].isEmpty() ? null : new Renter(d[3]),
                        new Milimeters(Integer.parseInt(d[4])),
                        new Milimeters(Integer.parseInt(d[5])),
                        new Milimeters(Integer.parseInt(d[6])));
            }
        }
    }


    public void readPayments(Path folder, Factory factory) {
        List<String> lines = readLines(folder, "payments.csv");
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] d = line.split(";", -1);
            String prefix = "payments.csv:" + (i + 1) + ": ";

            if (d.length != 3) {
                errors += prefix + "λάθος αριθμός πεδίων\n";
                continue;
            }

            String found = checkDate(d[0], prefix) + checkAmount(d[2], prefix);
            if (!flatExists(d[1], factory)) found += prefix + "άγνωστο διαμέρισμα " + d[1] + "\n";

            if (found.isEmpty()) {
                factory.createPayment(LocalDate.parse(d[0], DATE_FORMAT), d[1], parseCents(d[2]));
            }
            errors += found;
        }
    }

    public void readAllExpenses(Path folder, Factory factory) {
        try (Stream<Path> files = Files.list(folder.resolve("expenses"))) {
            files.map(f -> f.getFileName().toString())
                    .filter(n -> n.matches("\\d{4}-\\d{2}\\.csv"))
                    .sorted()
                    .forEach(n -> readExpenseFile(folder, "expenses/" + n, factory));
        } catch (IOException e) {
            errors += "expenses: δεν βρέθηκε ο φάκελος\n";
        }
    }

    private void readExpenseFile(Path folder, String name, Factory factory) {
        List<String> lines = readLines(folder, name);
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] d = line.split(";", -1);
            String prefix = name + ":" + (i + 1) + ": ";

            if (d.length != 5) {
                errors += prefix + "λάθος αριθμός πεδίων\n";
                continue;
            }

            String found = checkDate(d[0], prefix) + checkAmount(d[2], prefix);
            if (checkDate(d[0], prefix).isEmpty()) {
                String monthError = checkMonth(d[0], name);
                if (!monthError.isEmpty()) found += prefix + monthError + "\n";
            }

            if (d[3].startsWith("ΔΙΑΜΕΡΙΣΜΑ:")) {
                String id = d[3].substring("ΔΙΑΜΕΡΙΣΜΑ:".length());
                if (!flatExists(id, factory)) found += prefix + "άγνωστο διαμέρισμα " + id + "\n";
            } else if (!List.of("ΓΕΝΙΚΑ", "ΑΝΕΛΚΥΣΤΗΡΑΣ", "ΘΕΡΜΑΝΣΗ", "ΙΣΟΠΟΣΑ").contains(d[3])) {
                found += prefix + "άγνωστο κλειδί " + d[3] + "\n";
            }
            if (!d[4].equals("ΕΝΟΙΚΟΣ") && !d[4].equals("ΙΔΙΟΚΤΗΤΗΣ")) {
                found += prefix + "άγνωστος πληρωτής " + d[4] + "\n";
            }


            if (found.isEmpty()) {
                factory.createExpense(d[0], d[1], parseCents(d[2]), new Key(d[3]), d[4]);
            }
            errors += found;
        }
    }

    private List<String> readLines(Path folder, String name) {
        try {
            return Files.readAllLines(folder.resolve(name), StandardCharsets.UTF_8);
        } catch (IOException e) {
            errors += name + ": δεν διαβάζεται το αρχείο\n";
            return List.of();
        }
    }

    private boolean flatExists(String id, Factory factory) {
        return factory.getFlats().stream().anyMatch(f -> f.getId().equals(id));
    }

    private String checkDate(String s, String prefix) {
        try {
            LocalDate.parse(s, DATE_FORMAT);
            return "";
        } catch (DateTimeParseException e) {
            return prefix + "μη έγκυρη ημερομηνία " + s + "\n";
        }
    }

    // fileName: "expenses/2026-11.csv"   ή σκέτο "2026-11.csv"
    private String checkMonth(String date, String fileName) {
        YearMonth fileMonth = YearMonth.parse(
                fileName.substring(fileName.length() - 11, fileName.length() - 4));

        LocalDate d = LocalDate.parse(date, DateTimeFormatter
                .ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT));

        if (!YearMonth.from(d).equals(fileMonth)) {
            return "η ημερομηνία " + date + " δεν ανήκει στον μήνα " + fileMonth;
        }
        return "";
    }

    private String checkAmount(String s, String prefix) {
        return s.matches("-?\\d+,\\d{2}") ? "" : prefix + "μη έγκυρο ποσό " + s + "\n";
    }

    private long parseCents(String s) {
        return Long.parseLong(s.replace(",", ""));
    }



}
