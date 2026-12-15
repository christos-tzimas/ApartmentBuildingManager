package org.example;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Expense {
    private String date;
    private String description ;
    private Double cost;
    private Key key;
    private Person personWhoPays;

    private List<Share> shares;

    public Expense() {
        shares = new ArrayList<>();
    }

    public Expense(String date, String description, Double cost, Key key, Person personWhoPays) {
        this.date = date;
        this.description = description;
        this.cost = cost;
        this.key = key;
        this.personWhoPays = personWhoPays;
    }

    // Getters and Setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public Key getKey() {
        return key;
    }

    public void setKey(Key key) {
        this.key = key;
    }

    public Person getPersonWhoPays() {
        return personWhoPays;
    }

    public void setPersonWhoPays(Person personWhoPays) {
        this.personWhoPays = personWhoPays;
    }

    public List<Share> getShares() {
        return shares;
    }

    public void setShares(List<Share> shares) {
        this.shares = shares;
    }

    public void addShare(Share share) { shares.add(share);
    }

    @Override
    public String toString() {
        return "Expense{" +
                "date='" + date + '\'' +
                ", description='" + description + '\'' +
                ", cost=" + cost +
                ", key=" + key +
                ", personWhoPays=" + personWhoPays +
                ", shares=" + shares +
                '}';
    }
}
