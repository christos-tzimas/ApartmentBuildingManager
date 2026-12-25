package org.example.Commands;

import org.example.CalculateShare;
import org.example.model.Expense;
import org.example.model.Flat;
import org.example.model.Payment;
import org.example.model.Share;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Statement extends Command {
    private final YearMonth month;
    private final String flatId;

    public Statement(String month, String flatId) {
        this.month = YearMonth.parse(month);   // "2026-11"
        this.flatId = flatId;
    }

    @Override
    public void execute(List<Flat> flats, List<Expense> expenses, List<Payment> payments) {
        Flat flat = flats.stream()
                .filter(f -> f.getId().equals(flatId))
                .findFirst()
                .orElse(null);
        if (flat == null) {
            System.err.println("Δεν υπάρχει διαμέρισμα " + flatId);
            return;
        }

        // ένα Share για κάθε έξοδο, όλων των μηνών
        CalculateShare.createShares(flats, expenses);

        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/uuuu");
        String tenantLines = "", ownerLines = "";
        long tenantTotal = 0, ownerTotal = 0, previous = 0, paid = 0;

        for (Share share : flat.getShares()) {
            Expense e = share.getExpense();
            YearMonth m = YearMonth.from(LocalDate.parse(e.getDate(), format));
            long amount = share.getActualAmount();

            if (m.isBefore(month)) {
                previous += amount;
            } else if (m.equals(month) && amount != 0) {
                String line = e.getDate() + " " + e.getDescription() + " "
                        + CalculateShare.formatAmount(e.getCost()) + " "
                        + CalculateShare.formatAmount(amount) + "\n";

                if (e.getPersonWhoPays().equals("ΕΝΟΙΚΟΣ")) {
                    tenantLines += line;
                    tenantTotal += amount;
                } else {
                    ownerLines += line;
                    ownerTotal += amount;
                }
            }
        }

        for (Payment p : payments) {
            if (!p.getApartment_id().equals(flatId)) continue;
            YearMonth m = YearMonth.from(p.getDate());

            if (m.isBefore(month)) previous -= p.getCost();
            else if (m.equals(month)) paid += p.getCost();
        }

        System.out.println("Διαμέρισμα: " + flat.getId());
        System.out.println("Μήνας: " + month);
        System.out.println("Ιδιοκτήτης: " + flat.getOwner().getName());
        System.out.println("Ένοικος: "
                + (flat.getRenter() == null ? "-" : flat.getRenter().getName()));

        System.out.println("\nΧρεώσεις ενοίκου");
        System.out.print(tenantLines);
        System.out.println("Σύνολο " + CalculateShare.formatAmount(tenantTotal));

        System.out.println("\nΧρεώσεις ιδιοκτήτη");
        System.out.print(ownerLines);
        System.out.println("Σύνολο " + CalculateShare.formatAmount(ownerTotal));

        long balance = previous + tenantTotal + ownerTotal - paid;
        System.out.println("\nΠροηγούμενο υπόλοιπο " + CalculateShare.formatAmount(previous));
        System.out.println("Πληρωμές μήνα " + CalculateShare.formatAmount(paid));
        System.out.println("Νέο υπόλοιπο " + CalculateShare.formatAmount(balance));
    }
}