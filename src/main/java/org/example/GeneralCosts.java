package org.example;

import org.example.model.Flat;

// GeneralCosts = Strategy1

public class GeneralCosts implements SplitingStrategy {

    @Override
    public int getWeight(Flat flat) {
        return flat.getGeneralMilimeters().getValue();
    }
}
