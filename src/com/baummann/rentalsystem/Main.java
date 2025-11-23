package com.baummann.rentalsystem;

import com.baummann.rentalsystem.view.ConsoleMenu;

public class Main {
    // Start of the console-application
    public static void main(String[] args) {
        // Creates a ConsoleMenu-object
        ConsoleMenu menu = new ConsoleMenu();
        // Calls the method that loops the menu
        menu.start();
    }
}