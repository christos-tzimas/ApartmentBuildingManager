package org.example;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Split {
    private List<Flat> flats;
    private List<Expense> expenses;
    private SplitingStrategy splitingStrategy;
    private FlatOrder flatOrder;


    public Split() {
    }

    public Split(FlatOrder flatOrder) {
        this.flatOrder = flatOrder;
    }

    public String formatAmount(long cents) {
        long absoluteCents = Math.abs(cents);

        return String.format("%s%d,%02d",
                cents < 0 ? "-" : "",
                absoluteCents / 100,
                absoluteCents % 100);
    }

    public void showResults(List<Flat> flats,Expense expense) {
        long totalGeneral = 0;
        long totalElevator = 0;
        long totalHeating = 0;
        long totalEqual = 0;
        long totalIndividual = 0;

        System.out.println(expense.getDescription()+"\n");
        for (Flat flat : flats) {
            long general = 0;
            long elevator = 0;
            long heating = 0;
            long equal = 0;
            long individual = 0;

            for (Share share : flat.getInitialShares()) {

                String key = share.getExpense().getKey().getName();

                switch (key) {
                    case "ΓΕΝΙΚΑ":
                        general += Math.round(share.getAmount());
                        break;

                    case "ΑΝΕΛΚΥΣΤΗΡΑΣ":
                        elevator += Math.round(share.getAmount());
                        break;

                    case "ΘΕΡΜΑΝΣΗ":
                        heating += Math.round(share.getAmount());
                        break;

                    case "ΙΣΟΠΟΣΑ":
                        equal += Math.round(share.getAmount());
                        break;

                    default:
                        if (key.startsWith("ΔΙΑΜΕΡΙΣΜΑ:B1")) {
                            individual += Math.round(share.getAmount());
                        }
                        break;
                }
            }

            long total = general + elevator + heating + equal + individual;
            totalGeneral += general;
            totalElevator += elevator;
            totalHeating += heating;
            totalEqual += equal;
            totalIndividual += individual;
            System.out.println(
                    flat.getId() + " " +
                            formatAmount(general) + " " +
                            formatAmount(elevator) + " " +
                            formatAmount(heating) + " " +
                            formatAmount(equal) + " " +
                            formatAmount(individual) + " " +
                            formatAmount(total)
            );
        }
        long grandTotal = totalGeneral + totalElevator
                + totalHeating + totalEqual + totalIndividual;

        System.out.println("ΣΥΝΟΛΟ " +
                totalGeneral + " " +
                totalElevator + " " +
                totalHeating + " " +
                totalEqual + " " +
                totalIndividual + " " +
                grandTotal);
    }

    public int calculateWeightForFlat(Flat flat, Key key) {
        return key.getSplitingStrategy().getWeight(flat);
    }
    public int calculateTotalWeight(List<Flat> flats, Key key) {
        int totalWeight = 0;

        for (Flat flat : flats) {
            totalWeight += calculateWeightForFlat(flat, key);
        }

        return totalWeight;
    }
    public long calculateInitialShare(long A, int Wi, int totalWeight) {
        return (A * Wi) / totalWeight;
    }
    public long calculateActualShare(double share) {
        return (long) Math.floor(share);
    }

    public double calculateRemainder(long A, int Wi,int totalWeight) {
        double exactShare = (double) A * Wi / totalWeight;
        return exactShare - Math.floor(exactShare);
    }

    public void createShares(List<Flat> flats, List<Expense> expenses) {
        for (Flat flat : flats) {
            for (Expense expense : expenses) {
                int Wi = calculateWeightForFlat(flat, expense.getKey());
                int totalWeight = calculateTotalWeight(flats, expense.getKey());
                if (totalWeight == 0) {
                    continue;
                }
                long expenseAmount = Math.round(expense.getCost() * 100);
                long absoluteAmount = Math.abs(expenseAmount);

                long amount = calculateInitialShare(
                        absoluteAmount, Wi, totalWeight);

                double remainder = calculateRemainder(
                        absoluteAmount, Wi, totalWeight);

                if (expenseAmount < 0) {
                    amount = -amount;
                }

                flat.addShare(new Share(expense, amount, remainder));
            }
        }
    }

    public long calculateRemainingCents(List<Share> initialShares) {
        if (initialShares.isEmpty()) {
            return 0;
        }

        long totalExpense = Math.round(
                Math.abs(initialShares.get(0).getExpense().getCost()) * 100
        );

        long totalShares = 0;

        for (Share share : initialShares) {
            totalShares += Math.round(share.getAmount());
        }

        return totalExpense - totalShares;
    }


    public void distributeRemainingCents(List<Flat> flats, FlatOrder order, List<Share> expenseShares) {
        if (expenseShares.isEmpty()) {
            return;
        }

        List<Flat> flatList = new ArrayList<>(flats);
        List<Flat> sortedFlats = order.arrange(flatList);

        long remainingCents = calculateRemainingCents(expenseShares);

        boolean negativeExpense =
                expenseShares.get(0).getExpense().getCost() < 0;

        long adjustment = negativeExpense ? -1 : 1;

        for (int i = 0; i < remainingCents; i++) {

            Flat flat = sortedFlats.get(i);

            for (Share share : flat.getInitialShares()) {

                if (expenseShares.contains(share)) {
                    share.setAmount(share.getAmount() + adjustment);
                    break;
                }
            }
        }
    }

    public void distributeAllShares(List<Flat> flats, List<Expense> expenses) {

        for (int i = 0; i < expenses.size(); i++) {

            List<Share> expenseShares = new ArrayList<>();

            // Παίρνουμε το Share της συγκεκριμένης δαπάνης
            // από κάθε διαμέρισμα
            for (Flat flat : flats) {
                expenseShares.add(flat.getInitialShares().get(i));
            }

            // Ταξινόμηση με βάση το υπόλοιπο της συγκεκριμένης δαπάνης
            FlatOrder order = new DescendingOrder(i);

            // Διανομή των επιπλέον λεπτών
            distributeRemainingCents(flats, order, expenseShares);
        }
    }

    public void setFlatOrder(FlatOrder flatOrder) {
        this.flatOrder = flatOrder;
    }
}