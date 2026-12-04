/*
* Name: Lisa Raible
* Date: December 4, 2026
* Course: CSD-402
* Assignment: Module 1.3
* Description: Calculates the energy needed to heat water.
*/

import java.util.Scanner;

public class WaterHeating {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask the user for the amount of water.
        System.out.print("Enter the amount of water in kilograms: ");
        double waterMass = input.nextDouble();

        // Ask for the initial temperature.
        System.out.print("Enter the initial temperature in Celsius: ");
        double initialTemperature = input.nextDouble();

        // Ask for the final temperature.
        System.out.print("Enter the final temperature in Celsius: ");
        double finalTemperature = input.nextDouble();

        // Calculate the energy needed to heat the water.
        double Q = waterMass * (finalTemperature - initialTemperature) * 4184;

        // Display the calculated energy in joules.
        System.out.println("The energy needed is " + Q + " joules.");

        input.close();
    }
}