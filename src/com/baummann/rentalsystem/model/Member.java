package com.baummann.rentalsystem.model;

import com.baummann.rentalsystem.service.pricing.PricePolicy;

import java.util.ArrayList;
import java.util.List;

// Class that represents a member of the music club
public class Member {
    private int id;
    private String name;
    private PricePolicy policy;
    private List<Rental> history = new ArrayList<>();

    // Constructor to be able to make new members
    public Member(int id, String name, PricePolicy policy) {
        this.id = id;
        this.name = name;
        this.policy = policy;
    }

    // Getters for the info filled in by a user later
    public int getId() { return id; }
    public String getName() { return name; }
    public PricePolicy getPolicy() { return policy; }
    public List<Rental> getRentalHistory() { return history; }

    // Setters for info that can be changed
    public void setName(String name) { this.name = name; }
    public void setPolicy(PricePolicy policy) { this.policy = policy; }

    // Method to add a rental-object to the members rental-history
    public void addRental(Rental rental) {
        history.add(rental);
    }

    @Override
    public String toString() {
        return "Medlemsnummer: " + id + ", Namn: " + name + ", Medlemskap: " + policy.getClass().getSimpleName();
    }
}
