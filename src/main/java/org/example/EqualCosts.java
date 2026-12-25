package org.example;

import org.example.model.Flat;

// EqualCosts = Strategy4

public class EqualCosts implements SplitingStrategy{
    @Override
    public int getWeight(Flat flat) {
        return 1;
    }
}