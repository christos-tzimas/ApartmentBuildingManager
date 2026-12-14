package org.example;

public class Key {
    private String name;
   // private SplitingStrategy splitingStrategy;

    public Key(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Key{" +
                "name='" + name + '\'' +
                '}';
    }
}
