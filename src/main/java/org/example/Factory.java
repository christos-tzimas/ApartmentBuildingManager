package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Factory {
    //private List<Flat> flats = new ArrayList<>();
    //    private List<Payment> payments = new ArrayList<>();
    //
    //    //public Flat getOrCreateFlat(String id, Integer floor, Person owner, Person renter, Milimeters general, Milimeters elevator, Milimeters heat) {
    //    //        if (flats.containsKey(id)) {
    //    //            return flats.get(id);
    //    //        }
    //    //        Flat flat = new Flat(id, floor, owner, renter, general, elevator, heat);
    //    //        flats.put(id, flat);
    //    //        return flat;
    //    //    }
    //
    //    public Flat createFlat(String id, Integer floor, Person owner, Person renter, Milimeters general, Milimeters elevator, Milimeters heat) {
    //        Flat flat = new Flat(id, floor, owner, renter, general, elevator, heat);
    //        flats.add(flat);
    //        return flat;
    //    }
    //
    //    public Payment createPayment(String date, String apartment_id, Double cost) {
    //        Payment payment = new Payment(date, apartment_id, cost);
    //        payments.add(payment);
    //        return payment;
    //    }
    //
    //    public List<Flat> getFlats() { return flats; }
    //    public List<Payment> getPayments() { return payments; }

    private List<CsvItem> csvItems = new ArrayList<>();

    public CsvItem createCsvItem() {}
}
