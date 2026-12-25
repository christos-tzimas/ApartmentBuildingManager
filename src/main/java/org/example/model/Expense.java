package org.example.model;

public class Expense {
    private String date;
    private String description ;
    private Long cost;
    private Key key;
    private String personWhoPays;

    public Expense() {
    }

    public Expense(String date, String description, Long cost, Key key, String personWhoPays) {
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

    public Long getCost() {
        return cost;
    }

    public void setCost(Long cost) {
        this.cost = cost;
    }

    public Key getKey() {
        return key;
    }

    public void setKey(Key key) {
        this.key = key;
    }

    public String getPersonWhoPays() {
        return personWhoPays;
    }

    public void setPersonWhoPays(String personWhoPays) {
        this.personWhoPays = personWhoPays;
    }


    @Override
    public String toString() {
        return "Expense{" +
                "date='" + date + '\'' +
                ", description='" + description + '\'' +
                ", cost=" + cost +
                ", key=" + key +
                ", personWhoPays=" + personWhoPays +
                '}';
    }
}
