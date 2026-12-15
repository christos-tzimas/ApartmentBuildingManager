package org.example;

import java.util.List;

// InOrder = Strategy1

public class InOrder implements FlatOrder {
    @Override
    public List<Flat> arrange(List<Flat> flats) {
        return flats;
    }
}
