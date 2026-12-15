package org.example;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class CSVReader {

    public void readFlats(String flatsFile, Factory flatFactory) {

        try (BufferedReader br = new BufferedReader(new FileReader(flatsFile))) {

            String line;

            // Παράλειψη της επικεφαλίδας
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(";", -1);
                String id = data[0];
                Integer floor = Integer.parseInt(data[1]);
                Person owner = new Owner(data[2]);
                Person renter = data[3].isEmpty() ? null : new Renter(data[3]);
                Milimeters general = new Milimeters(Integer.parseInt(data[4]));
                Milimeters elevator = new Milimeters(Integer.parseInt(data[5]));
                Milimeters heat = new Milimeters(Integer.parseInt(data[6]));

                Flat flat = flatFactory.createFlat(id, floor, owner, renter, general, elevator, heat,new ArrayList<>());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void readPayments(String paymentsFile, Factory factory) {

        try (BufferedReader br = new BufferedReader(new FileReader(paymentsFile))) {

            String line;

            // Παράλειψη της επικεφαλίδας
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(";", -1);
                String date = data[0];
                String apartment_id = data[1];
                Double cost = Double.parseDouble(data[2].replace(",", "."));

                factory.createPayment(date, apartment_id, cost);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void readExpensesDirectory(String expensesDirectory, Factory factory) {

        File folder = new File(expensesDirectory);

        File[] files = folder.listFiles((dir, name) ->
                name.matches("\\d{4}-\\d{2}\\.csv"));

        if (files == null) {
            System.out.println("No expense files found.");
            return;
        }

        for (File file : files) {
            readExpenseFile(file.getPath(), factory);
        }
    }

    public void readExpenseFile(String expenseFile, Factory factory) {

        try (BufferedReader br = new BufferedReader(new FileReader(expenseFile))) {

            String line;

            // Παράλειψη της επικεφαλίδας
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(";", -1);

                String date = data[0];
                String description = data[1];
                Double cost = Double.parseDouble(data[2].replace(",", "."));
                Key key = new Key(data[3]);
                String person = data[4];
                Person personWhoPays = null;

                if (person.equals("ΕΝΟΙΚΟΣ")) {
                    for (Flat flat : factory.getFlats()) {
                        if (flat.getRenter() != null) {
                            personWhoPays = flat.getRenter();
                            break;
                        }
                    }
                } else {
                for (Flat flat : factory.getFlats()) {
                    if (flat.getOwner() != null) {
                        personWhoPays = flat.getOwner();
                        break;
                    }
                }
            }
                factory.createExpense(date, description, cost, key, personWhoPays);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
