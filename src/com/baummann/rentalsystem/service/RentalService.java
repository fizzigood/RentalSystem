package com.baummann.rentalsystem.service;

import com.baummann.rentalsystem.data.Inventory;
import com.baummann.rentalsystem.model.Item;
import com.baummann.rentalsystem.model.Member;
import com.baummann.rentalsystem.model.Rental;
import com.baummann.rentalsystem.service.pricing.PricePolicy;
// From the java-toolbox to be able to work with dates and ArrayLists:
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// A class that contains business-logic to handle rentals
public class RentalService {
    // Access to the Inventory-class
    private Inventory inventory;
    private List<Rental> rentals = new ArrayList<>();

    // Constructor that takes inventory as a parameter in the ConsoleMenu-class and gives the whole application access to the same inventory-object.
    public RentalService(Inventory inventory) {
        this.inventory = inventory;
    }

    //Method that lets a member rent an Item
    public void rentItem(Member member, int itemId, LocalDate start, LocalDate end) {

        // Get item with id
        Item item = inventory.findItemById(itemId);

        // Controlls that the item exists in the inventory
        if (item == null) {
            System.out.println("Vi kunde inte hitta någon utrustning med det artikelnumret. " + itemId);
        }

        // Controlls if the item is available
        if (item.isRented()) {
            System.out.println("Den här är redan uthyrd. " + item.getName());
            return;
        }

        PricePolicy policy = member.getPolicy();

        // Creates a new rental
        Rental rental = new Rental(member, item, start, end, policy);
        rentals.add(rental);

        // Marks the item as rented
        item.setRented(true);

        // Adds the rental-object to the members history
        member.addRental(rental);

        System.out.println("Uthyrning påbörjad: " + rental);
    }

    // Method to return an item
    public void returnItem(int itemId) {

        // Controls that the item exists in the inventory
        Item item = inventory.findItemById(itemId);

        if (item == null) {
            System.out.println("Vi kunde inte hitta någon utrustning med det artikelnumret. " + itemId);
        }
        // Controls if the item is already marked as available
        if (!item.isRented()) {
            System.out.println("Den är återlämnad. " + item.getName());
        }

        // Marks the item as available
        item.setRented(false);
        System.out.println("Uthyrning avslutad för " + item.getName() + " " + itemId);
    }

    //Method that sums the totalPrice of rented items
    public double calculateRentalRevenue() {
        double total = 0.0;
        for (Rental r : rentals) total += r.getTotalPrice();
        return total;
    }
}
