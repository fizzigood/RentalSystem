package com.baummann.rentalsystem.model;

// Class that inherits from the Item-class through 'extends', and adds 'brand'
public class Instrument extends Item {
    private String brand;

    // Constructor to create a new Item of Instrument-type
    public Instrument(int id, String name, String brand, double price) {
        super(id, name, price); // 'super' refers to the constructor in the Item-class
        this.brand = brand; // adds the unique property to the constructor
    }

    // Getter/Setter
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    @Override
    public String toString() {
        return "Instrument: " + "Namn: " + getName() + ", Märke: " + brand + ", Pris:" + getPrice() + (isRented() ? " (Uthyrd)" : " (Tillgänglig)");
    }
}
