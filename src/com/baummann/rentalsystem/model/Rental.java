package com.baummann.rentalsystem.model;

// Used for start- and end-date for rentals
import com.baummann.rentalsystem.service.pricing.PricePolicy;

import java.time.LocalDate;

// A class that connects members with rental periods
public class Rental {
    private Member member;
    private Item item;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalPrice;

    // Constructor to create a rental-object and takes the necessary values
    public Rental(Member member, Item item, LocalDate startDate, LocalDate endDate, PricePolicy policy) {
        this.member = member;
        this.item = item;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = policy.calculatePrice(item, startDate, endDate); // Uses the method from PricePolicy-interface to calculate the total price
    }

    // Getter lets classes outside this one read the value
    public double getTotalPrice() { return totalPrice; }

    @Override
    public String toString() {
        return member.getName() + " har hyrt " + item.getName() + " från " + startDate + " till " + endDate + " (Totalt hyrpris: " + totalPrice + ")";
    }
}