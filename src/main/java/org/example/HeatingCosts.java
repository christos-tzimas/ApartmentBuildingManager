package org.example;

import org.example.model.Flat;

// HeatingCosts = Strategy3

public class HeatingCosts implements SplitingStrategy {

    @Override
    public int getWeight(Flat flat) {
        return flat.getHeatMilimeters().getValue();
    }
}