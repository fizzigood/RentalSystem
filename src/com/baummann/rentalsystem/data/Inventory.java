package com.baummann.rentalsystem.data;

import com.baummann.rentalsystem.model.Item;

import java.util.ArrayList;
import java.util.List;

// A class that stores all rentable articles and methods to sort through them in other classes
public class Inventory {
    private List<Item> items = new ArrayList<>();

    // Adds a new item
    public void addItem(Item item) { items.add(item); }

    // Find item by id
    public Item findItemById(int id) {
        for (Item item : items) {
            if (item.getId() == id) {
                return item; // Items found
            }
        }
        return null; // No items found
    }

    // Prints all items to console
    public void listItems() { items.forEach(System.out::println); }

    // Controlls if a specific object exists in the inventory before renting or returning
    public boolean containsItem(Item item) {
        return items.contains(item);
    }
}
