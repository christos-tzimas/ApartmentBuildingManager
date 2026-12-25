package org.example.Commands;

import org.example.CalculateShare;
import org.example.DescendingOrder;
import org.example.SplitingStrategy;
import org.example.model.*;
import java.util.List;

import java.util.ArrayList;
import java.util.List;

public class Split extends Command {
    private final String month;   // "2026-11"

    public Split(String month) {
        this.month = month;
    }

    @Override
    public void execute(List<Flat> flats, List<Expense> expenses, List<Payment> payments) {
        // μόνο τα έξοδα του μήνα:  "2026-11" -> "/11/2026"
        String date = "/" + month.substring(5) + "/" + month.substring(0, 4);
        List<Expense> monthExpenses = expenses.stream()
                .filter(e -> e.getDate().endsWith(date))
                .toList();

        CalculateShare calculateShare = new CalculateShare();

        calculateShare.createShares(flats, monthExpenses);
        printTable(flats);
    }


    private void printTable(List<Flat> flats) {
        List<String> keys = List.of("ΓΕΝΙΚΑ", "ΑΝΕΛΚΥΣΤΗΡΑΣ", "ΘΕΡΜΑΝΣΗ", "ΙΣΟΠΟΣΑ");
        long[] totals = new long[6];   // 4 = ΑΤΟΜΙΚΑ, 5 = ΣΥΝΟΛΟ

        System.out.println("ΔΙΑΜ.\tΓΕΝΙΚΑ\tΑΝΕΛΚ.\tΘΕΡΜ.\tΙΣΟΠΟΣΑ\tΑΤΟΜΙΚΑ\tΣΥΝΟΛΟ");

        for (Flat flat : flats) {
            long[] row = new long[6];
            for (Share share : flat.getShares()) {
                int col = keys.indexOf(share.getExpense().getKey().getName());
                if (col < 0) col = 4;
                row[col] += share.getActualAmount();
                row[5] += share.getActualAmount();
            }
            for (int c = 0; c < 6; c++) totals[c] += row[c];
            printRow(flat.getId(), row);
        }
        printRow("ΣΥΝΟΛΟ", totals);
    }

    private void printRow(String label, long[] values) {
        StringBuilder line = new StringBuilder(label);
        CalculateShare calculateShare = new CalculateShare();
        for (long v : values) line.append("\t").append(calculateShare.formatAmount(v));
        System.out.println(line);
    }

}

