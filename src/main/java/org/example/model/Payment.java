package org.example.model;

import java.time.LocalDate;

public class Payment {
    private LocalDate date;
    private String apartment_id;
    private Long cost;

    public Payment() {
    }

    public Payment(LocalDate date, String apartment_id, Long cost) {
        this.date = date;
        this.apartment_id = apartment_id;
        this.cost = cost;
    }

    //Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getApartment_id() {
        return apartment_id;
    }

    public void setApartment_id(String apartment_id) {
        this.apartment_id = apartment_id;
    }

    public Long getCost() {
        return cost;
    }

    public void setCost(Long cost) {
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
