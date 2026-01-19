package com.yurii.pavlenko;

/**
 * Task_43_App: Amusement Park Ticketing System.
 * Demonstrates nested ternary operators to categorize visitors
 * into Child, Teen, Adult, or Senior groups based on age.
 */
public class Task_43_App {
    public static void main(String[] args) {
        // Visitor's age for category determination
        int visitorAge = 25;

        // Nested ternary operators for multi-level categorization
        // Clean Code Tip: Line breaks help make nested ternaries readable.
        String ticketCategory = (visitorAge < 7) ? "Child" :
                (visitorAge <= 17) ? "Teen" :
                        (visitorAge <= 64) ? "Adult" : "Senior";

        // Output the identified ticket category
        System.out.println("Age: " + visitorAge + " | Category: " + ticketCategory);
    }
}
