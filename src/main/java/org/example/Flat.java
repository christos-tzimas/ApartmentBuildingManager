package org.example;

public class Flat {

    private String id;
    private Integer floor;
    private Person owner;
    private Person renter; //optional
    private Milimeters generalMilimeters;
    private Milimeters elevatorMilimeters;
    private Milimeters heatMilimeters;

    public Flat() {
    }

    public Flat(String id, Integer floor, Person owner, Person renter, Milimeters generalMilimeters, Milimeters elevatorMilimeters, Milimeters heatMilimeters) {
        this.id = id;
        this.floor = floor;
        this.owner = owner;
        this.renter = renter;
        this.generalMilimeters = generalMilimeters;
        this.elevatorMilimeters = elevatorMilimeters;
        this.heatMilimeters = heatMilimeters;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getFloor() {
        return floor;
    }

    public void setFloor(Integer floor) {
        this.floor = floor;
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    public Person getRenter() {
        return renter;
    }

    public void setRenter(Person renter) {
        this.renter = renter;
    }

    public Milimeters getGeneralMilimeters() {
        return generalMilimeters;
    }

    public void setGeneralMilimeters(Milimeters generalMilimeters) {
        this.generalMilimeters = generalMilimeters;
    }

    public Milimeters getElevatorMilimeters() {
        return elevatorMilimeters;
    }

    public void setElevatorMilimeters(Milimeters elevatorMilimeters) {
        this.elevatorMilimeters = elevatorMilimeters;
    }

    public Milimeters getHeatMilimeters() {
        return heatMilimeters;
    }

    public void setHeatMilimeters(Milimeters heatMilimeters) {
        this.heatMilimeters = heatMilimeters;
    }

    @Override
    public String toString() {
        return "Flat{" +
                "id='" + id + '\'' +
                ", floor=" + floor +
                ", owner=" + owner +
                ", renter=" + renter +
                ", generalMilimeters=" + generalMilimeters.getValue() +
                ", elevatorMilimeters=" + elevatorMilimeters.getValue() +
                ", heatMilimeters=" + heatMilimeters.getValue() +
                '}';
    }
}
