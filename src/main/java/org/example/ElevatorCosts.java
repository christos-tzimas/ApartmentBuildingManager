package org.example;

public class ElevatorCosts implements SplitingStrategy {

    @Override
    public int getWeight(Flat flat) {
        return flat.getElevatorMilimeters().getValue();
    }
}