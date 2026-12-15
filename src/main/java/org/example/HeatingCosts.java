package org.example;

public class HeatingCosts implements SplitingStrategy {

    @Override
    public int getWeight(Flat flat) {
        return flat.getHeatMilimeters().getValue();
    }
}