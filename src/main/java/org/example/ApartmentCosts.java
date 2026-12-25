package org.example;

import org.example.model.Flat;

// ApartmentCosts = Strategy5

public class ApartmentCosts implements SplitingStrategy {

    private String apartmentId;

    public ApartmentCosts(String apartmentId) {
        this.apartmentId = apartmentId;
    }

    @Override
    public int getWeight(Flat flat) {
        return flat.getId().equals(apartmentId) ? 1 : 0;
    }
}
