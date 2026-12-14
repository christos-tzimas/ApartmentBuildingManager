package org.example;

public class Payment {
    private String date;
    private String apartment_id;
    private Double cost;

    public Payment() {
    }

    public Payment(String date, String apartment_id, Double cost) {
        this.date = date;
        this.apartment_id = apartment_id;
        this.cost = cost;
    }

    //Getters and Setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getApartment_id() {
        return apartment_id;
    }

    public void setApartment_id(String apartment_id) {
        this.apartment_id = apartment_id;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "date='" + date + '\'' +
                ", apartment_id='" + apartment_id + '\'' +
                ", cost=" + cost +
                '}';
    }
}
