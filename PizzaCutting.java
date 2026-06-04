//Author:     Rajveer Singh Brar
//Date:        June 4, 2026
//Description: COSC 1200 Assignment 1 - Pizza Cutting
//This program calculates the number of slices a pizza can be divided into based on its diameter, and computes the area
//of each slice. Accepts diameters from 6" to 24" inclusive.


import java.util.Scanner;

public class PizzaCutting {

    public static void main(String[] args) {

        // Constant for PI used in area calculation
        final double PI = Math.PI;

        // Scanner for reading user input
        Scanner input = new Scanner(System.in);

        // Variables
        double diameter;       // Pizza diameter entered by user
        int    numSlices;      // Number of slices based on diameter
        double radius;         // Radius = diameter / 2
        double totalArea;      // Total area of the pizza (pi * r^2)
        double sliceArea;      // Area of each individual slice
        boolean validInput;    // Flag to control input validation loop

        // --- Input Loop: keep asking until a valid diameter is entered ---
        do {
            System.out.print("Please enter the diameter of your pizza: ");
            diameter = input.nextDouble();

            // Validate: diameter must be between 6 and 24 inclusive
            if (diameter >= 6.0 && diameter <= 24.0) {
                validInput = true;
            } else {
                validInput = false;
                System.out.println("Error: Pizza must have a diameter in the range of 6\" to 24\" inclusive! Please try again.");
            }

        } while (!validInput);

        // --- Determine number of slices based on diameter ---
        if (diameter >= 6.0 && diameter < 8.0) {
            numSlices = 4;
        } else if (diameter >= 8.0 && diameter < 12.0) {
            numSlices = 6;
        } else if (diameter >= 12.0 && diameter < 14.0) {
            numSlices = 8;
        } else if (diameter >= 14.0 && diameter < 16.0) {
            numSlices = 10;
        } else if (diameter >= 16.0 && diameter < 20.0) {
            numSlices = 12;
        } else {
            // diameter >= 20.0 && diameter <= 24.0
            numSlices = 16;
        }

        // --- Calculate pizza area and area per slice ---
        radius    = diameter / 2.0;
        totalArea = PI * radius * radius;
        sliceArea = totalArea / numSlices;

        // --- Output results ---
        // Format diameter: show as integer if it has no fractional part, otherwise show decimal
        if (diameter == (int) diameter) {
            System.out.printf("A %d\" pizza will yield %d slices.%n", (int) diameter, numSlices);
        } else {
            System.out.printf("A %.2f\" pizza will yield %d slices.%n", diameter, numSlices);
        }

        System.out.printf("Each slice will have an area of %.2f square inches.%n", sliceArea);

        // Close the scanner
        input.close();

    } // end main

} // end class PizzaCutting