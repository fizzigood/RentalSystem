package com.baummann.rentalsystem.view;

// From the java-toolbox to be able to work with dates and to read user input:
import com.baummann.rentalsystem.data.Inventory;
import com.baummann.rentalsystem.data.MemberRegistry;
import com.baummann.rentalsystem.model.*;
import com.baummann.rentalsystem.service.pricing.Premium;
import com.baummann.rentalsystem.service.pricing.PricePolicy;
import com.baummann.rentalsystem.service.pricing.Standard;
import com.baummann.rentalsystem.service.pricing.Student;
import com.baummann.rentalsystem.service.MembershipService;
import com.baummann.rentalsystem.service.RentalService;

import java.time.LocalDate;
import java.util.Scanner;

// A class that lets a user add, search and change member info, see what items are available to rent, rent equipment and instruments and finish rental-periods. It also shows total revenue.
public class ConsoleMenu {
    private Inventory inventory = new Inventory(); // Creates one inventory-object to store items
    private MemberRegistry memberRegistry = new MemberRegistry(); // Creates one MemberRegistry-object to store members
    private MembershipService membershipService = new MembershipService(memberRegistry); // Creates one membershipService-object that has the business logic to handle info in the memberRegistry
    private RentalService rentalService = new RentalService(inventory); // Creates one rentalService-object that has the business logic to handle info in the inventory
    private Scanner scanner = new Scanner(System.in); // Listens to the keyboard

    public ConsoleMenu() {
        // Adds some data as example
        inventory.addItem(new Instrument(1, "Gitarr", "Fender", 100));
        inventory.addItem(new Instrument(2, "Piano","Yamaha", 150));
        inventory.addItem(new Equipment(3, "Förstärkare", 50));
        inventory.addItem(new Equipment(4, "Mikrofon", 30));
        membershipService.addMember(1, "Anna Svensson", new Standard());
        membershipService.addMember(2, "Göran Larsson", new Premium());
        membershipService.addMember(3, "Stina Rask", new Student());

        // Adds some rentals to history
        Member anna = memberRegistry.findMemberById(1);
        Member göran = memberRegistry.findMemberById(2);
        Member stina = memberRegistry.findMemberById(3);

        Item guitar = inventory.findItemById(1);
        Item piano = inventory.findItemById(2);
        Item amp = inventory.findItemById(3);

        // Anna rented a guitar
        rentalService.rentItem(anna, 1, LocalDate.of(2025, 10, 1), LocalDate.of(2025, 10, 3));

        // Göran rented a piano
        rentalService.rentItem(göran, 2, LocalDate.of(2025, 9, 20), LocalDate.of(2025, 9, 21));

        // Stina rented an amplifier
        rentalService.rentItem(stina, 3, LocalDate.of(2025, 10, 5), LocalDate.of(2025, 10, 9));
    }

    // Method that handles the menu-loop with a switch
    public void start() {
        boolean running = true; // When running turns false the loop ends

        while (running) {
            System.out.println("\n1. Lägg till medlem\n2. Se medlemmar\n3. Se uthyrningshistorik\n4. Se artiklar\n5. Boka utrustning\n6. Lämna tillbaka utrustning \n7. Summera intäkter\n8. Avsluta");
            System.out.print("Välj: ");
            int choice = Integer.parseInt(scanner.nextLine()); // User enters a number that is parsed into an int that is represented in the switch/case below

            switch (choice) {
                case 1 -> addMember();
                case 2 -> memberRegistry.listMembers();
                case 3 -> showRentalHistory();
                case 4 -> inventory.listItems();
                case 5 -> {
                    System.out.println("Vår utrustning:");
                    inventory.listItems();
                    bookRental();
                }
                case 6 -> {
                    System.out.println("Vår utrustning:");
                    inventory.listItems();
                    returnRental();
                }
                case 7 -> showTotalRevenue();
                case 8 -> running = false;
                default -> System.out.println("Ogiltigt val."); // If the user enters anything else than a number this will be the default-message to console
            }
        }
        scanner.close(); // Not as much garbage
        System.out.println("Programmet avslutas.");
    }

    // Method that takes input and interacts with the MembershipService-class to add members to the registry
    private void addMember() {
        System.out.print("Medlemsnummer: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Namn: ");
        String name = scanner.nextLine();
        System.out.print("Medlemskap (Standard/Student/Premium): ");
        String level = scanner.nextLine();

        PricePolicy policy = switch (level.toLowerCase()) { // Converts user input to lower case and turns it into the right price policy
            case "student" -> new Student();
            case "premium" -> new Premium();
            default -> new Standard();
        };
        membershipService.addMember(id, name, policy);
    }

    // Method that takes input to book a rental with the Inventory-, MemberRegistry- and RentalService-class
    private void bookRental() {
        System.out.print("Medlemsnummer: "); int memberId = Integer.parseInt(scanner.nextLine());
        System.out.print("Artikelnummer: "); int itemId = Integer.parseInt(scanner.nextLine());
        System.out.print("Start (yyyy-mm-dd): "); LocalDate start = LocalDate.parse(scanner.nextLine());
        System.out.print("Slut (yyyy-mm-dd): "); LocalDate end = LocalDate.parse(scanner.nextLine());

        // Finds the member and the item
        Member member = membershipService.findMemberById(memberId);
        Item item = inventory.findItemById(itemId);

        // If both member and item exists (are not null) it gets the pricepolicy and connects to the RentalService-class
        if (member != null && item != null) {
            PricePolicy policy = member.getPolicy();
            rentalService.rentItem(member, itemId, start, end);
        } else { // if it could not find either, prints message to console
            System.out.println("Vi kunde inte utföra bokningen då medlemmen eller artikeln saknas.");
        }
    }

    // Method that takes user info to end a rental with the RentalService-class
    private void returnRental() {
        System.out.print("Ange artikelnummer: ");
        int itemId = Integer.parseInt(scanner.nextLine());
        rentalService.returnItem(itemId);
    }

    // Method to show rental history for a specific member
    private void showRentalHistory() {
       System.out.print("Medlemsnummer: ");
       int id = Integer.parseInt(scanner.nextLine());
       Member member = membershipService.findMemberById(id);

       if (member == null) {
           System.out.println("Ingen medlem hittades.");
           return;
       }
       System.out.println("Uthyrningshistorik för " + member.getName() + ":");

       if (member.getRentalHistory().isEmpty()) {
           System.out.println("Inga tidigare uthyrningar registrerade för " + member.getName());
           return;
       }

       // Print all rentals made by the member to console
        for(Rental rental : member.getRentalHistory()) {
            System.out.println(rental);
        }
    }

    // Method to show total revenue from rentals and membership fees
    private void showTotalRevenue(){
     double rentalRevenue = rentalService.calculateRentalRevenue();
     double memberRevenue = membershipService.calculateMembershipRevenue();
     double totalRevenue = rentalRevenue + memberRevenue;

     System.out.println("Totala intäkter: " + totalRevenue + " sek.");
     System.out.println("Varav hyresintäkter: " + rentalRevenue + " sek." + " och medlemsavgifter: " + memberRevenue + " sek.");
    }
}

