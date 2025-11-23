package com.baummann.rentalsystem.service.pricing;
// Imports LocalDate to handle dates for rental
import com.baummann.rentalsystem.model.Item;

import java.time.LocalDate;

// A class that implements the PricePolicy-interface
public class Student implements PricePolicy {

    // Implementation of the necessary methods:
    public double calculatePrice(Item item, LocalDate start, LocalDate end) {
        long days = end.toEpochDay() - start.toEpochDay() + 1;
        return item.getPrice() * days * 0.8; // 20% discount
    }

    @Override
    public double getMembershipFee() {
        return 20;
    }
}
