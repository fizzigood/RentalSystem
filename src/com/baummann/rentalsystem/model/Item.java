package com.baummann.rentalsystem.model;

// An abstract class that represents rentable items
public abstract class Item {
    private final int id; // is final because id is unique and should never be changed for any item
    private String name;
    private Double price;
    private boolean rented;

    // A constructor that takes common info for all kinds of items
    public Item(int id, String name, Double price) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.rented = false; // All new items are available as standard
    }

    //Getters
    public int getId() {return id;}
    public String getName() {return name;}
    public Double getPrice() {return price;}
    public boolean isRented() {return rented;}

    // Setters for changeable information
    public void setName(String name) {this.name = name;}
    public void setPrice(Double price) {this.price = price;}
    public void setRented(boolean rented) {this.rented = rented;}

    // Returns a default description of the object and its availability
    @Override
    public String toString() {
        return "Artikelnummer: " + id + ", Namn: " + name + ", Pris per dag: " + price + (rented ? " (Uthyrd)" : " (Tillgänglig)");
    }
}
