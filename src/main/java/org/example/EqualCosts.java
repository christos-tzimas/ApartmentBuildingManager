package org.example;

import java.util.HashMap;
import java.util.Map;

public class EqualCosts implements SplitingStrategy{
    @Override
    public int getWeight(Flat flat) {
        return 1;
    }
}