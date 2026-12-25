package org.example;

import org.example.model.Flat;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Comparator

public class DescendingOrder implements Comparator<Flat> {
    private int i;
    public DescendingOrder(int i) {
        this.i = i;
    }

    @Override
    public int compare(Flat flat1, Flat flat2) {
        long remainder1 = flat1.getShares().get(i).getRemainder();
        long remainder2 = flat2.getShares().get(i).getRemainder();

        return Long.compare(remainder2, remainder1);
    }
}
