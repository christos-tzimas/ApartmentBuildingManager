package org.example;

public class GeneralCosts implements SplitingStrategy {

    @Override
    public int getWeight(Flat flat) {
        return flat.getGeneralMilimeters().getValue();
    }
}
