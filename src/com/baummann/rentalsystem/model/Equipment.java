package com.baummann.rentalsystem.model;

// A class that inherits from Item
public class Equipment extends Item {
    public Equipment(int id, String name, double price) {
        super(id, name, price); // Calls constructor from Item
    }
}
