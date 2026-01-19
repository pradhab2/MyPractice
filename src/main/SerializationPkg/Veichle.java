package main.SerializationPkg;

import java.io.Serializable;

public class Veichle implements Serializable {
    String brand;
    String model;
    int year;

    public Veichle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }
}
