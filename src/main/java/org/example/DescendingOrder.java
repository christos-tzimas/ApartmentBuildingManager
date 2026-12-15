package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Alphabetical = strategy2

public class DescendingOrder implements FlatOrder,Comparator<Flat> {
    private int i;
    public DescendingOrder(int i) {
        this.i = i;
    }
    @Override
    public List<Flat> arrange(List<Flat> flats) {
        List<Flat> sortedFlats = new ArrayList<>(flats);

        sortedFlats.sort(this); // με βαση τη διαφανεια 36 στισ διαφανειες των collection - comparators

        return sortedFlats;
    }

    @Override
    public int compare(Flat flat1, Flat flat2) {
        double remainder1 = flat1.getInitialShares().get(i).getRemainder();
        double remainder2 = flat2.getInitialShares().get(i).getRemainder();

        return Double.compare(remainder2, remainder1);
    }
}
