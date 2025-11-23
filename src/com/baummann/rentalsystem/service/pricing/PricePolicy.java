package com.baummann.rentalsystem.service.pricing;

// Imports LocalDate to handle the rental period
import com.baummann.rentalsystem.model.Item;

import java.time.LocalDate;

// Interface with a collection of abstract methods that has to be used in implementations and a standard on how membership levels handles fees
public interface PricePolicy {

    double calculatePrice(Item item, LocalDate start, LocalDate end); // Method that takes three parameters to calculate the total price for the rental period
    double getMembershipFee(); // Method that returns the fee for the specific membership level that is set in the different implementations
}
