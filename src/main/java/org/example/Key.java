package org.example;

public class Key {

    private String name;
    private SplitingStrategy splitingStrategy;

    public Key(String name) {
        this.name = name;

        switch (name) {
            case "ΓΕΝΙΚΑ":
                this.splitingStrategy = new GeneralCosts();
                break;

            case "ΑΝΕΛΚΥΣΤΗΡΑΣ":
                this.splitingStrategy = new ElevatorCosts();
                break;

            case "ΘΕΡΜΑΝΣΗ":
                this.splitingStrategy = new HeatingCosts();
                break;

            case "ΙΣΟΠΟΣΑ":
                this.splitingStrategy = new EqualCosts();
                break;

            default:
                if (name.startsWith("ΔΙΑΜΕΡΙΣΜΑ:")) {
                    String apartmentId = name.substring("ΔΙΑΜΕΡΙΣΜΑ:".length());
                    this.splitingStrategy = new ApartmentCosts(apartmentId);
                } else {
                    throw new IllegalArgumentException("Unknown key: " + name);
                }
        }
    }

    public String getName() {
        return name;
    }

    public SplitingStrategy getSplitingStrategy() {
        return splitingStrategy;
    }

    @Override
    public String toString() {
        return "Key{" +
                "name='" + name + '\'' +
                ", splitingStrategy=" + splitingStrategy +
                '}';
    }
}
