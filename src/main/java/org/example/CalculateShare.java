package org.example;

import org.example.model.Expense;
import org.example.model.Flat;
import org.example.model.Share;

import java.util.ArrayList;
import java.util.List;

public class CalculateShare {
    public static void createShares(List<Flat> flats, List<Expense> expenses) {
        flats.forEach(Flat::clearShares);

        for (int i = 0; i < expenses.size(); i++) {
            Expense expense = expenses.get(i);
            SplitingStrategy strategy = expense.getKey().getSplitingStrategy();
            long amount = expense.getCost();
            long a = Math.abs(amount);

            long totalWeight = 0;
            for (Flat flat : flats) totalWeight += strategy.getWeight(flat);

            long left = a;
            for (Flat flat : flats) {
                long w = strategy.getWeight(flat);
                flat.addShare(new Share(expense, a * w / totalWeight, a * w % totalWeight));
                left -= a * w / totalWeight;
            }

            List<Flat> sorted = new ArrayList<>(flats);
            sorted.sort(new DescendingOrder(i));
            for (int k = 0; k < left; k++) sorted.get(k).getShares().get(i).addCent();

            if (amount < 0)
                for (Flat flat : flats) flat.getShares().get(i).negate();
        }
    }

    public static String formatAmount(long cents) {
        long a = Math.abs(cents);
        return String.format("%s%d,%02d", cents < 0 ? "-" : "", a / 100, a % 100);
    }
}
