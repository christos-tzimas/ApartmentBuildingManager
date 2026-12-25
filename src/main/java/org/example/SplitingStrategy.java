package org.example;

import org.example.model.Flat;

// Strategy = SplitingStrategy
// algorithm() = getWeight()
public interface SplitingStrategy {
    int getWeight(Flat flat);
}
