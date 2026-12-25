package org.example;

import org.example.model.Flat;

// ElevatorCosts = Strategy2

public class ElevatorCosts implements SplitingStrategy {
    @Override
    public int getWeight(Flat flat) {
        return flat.getElevatorMilimeters().getValue();
    }
}