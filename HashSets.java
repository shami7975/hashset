/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hashsets;

import java.util.HashSet;
import java.util.Set;

public class HashSets {
    public static void main(String[] args) {
        // Create a HashSet of Strings
        Set<String> countries = new HashSet<>();

        // Adding elements to the HashSet
        countries.add("Sri Lanka");
        countries.add("India");
        countries.add("Australia");
        countries.add("India"); // Duplicate, will be ignored
        countries.add(null);    // null is allowed

        // Display the HashSet (order not guaranteed)
        System.out.println("Countries in HashSet:");
        System.out.println(countries);

        // Check if a specific country exists
        if (countries.contains("India")) {
            System.out.println("India is in the set.");
        }

        // Remove an element
        countries.remove("Australia");

        // Iterate over the HashSet
        System.out.println("\nRemaining countries:");
        for (String country : countries) {
            System.out.println(country);
        }

        // Display the size
        System.out.println("Total countries: " + countries.size());
    }
}

