package org.example;

// Strategy = PlayOrder
// algorithm() = arrange()

import java.util.List;

public interface FlatOrder {
    List<Flat> arrange(List<Flat> flats);
}
