/*
* Name: Lisa Raible
* Date: December 13, 2026
* Course: CSD-402 Java for Programmers
* Assignment: Module 2.2
* Description: This program allows the user to play Rock-Paper-Scissors against the computer and displays the results.
*/

import java.util.Scanner;

public class RockPaperScissors {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Generate a random number between 1 and 3.
        int computerChoice = (int)(Math.random() * 3 + 1);
        int userChoice;

        String computerSelection;
        String userSelection;

        //Display the game menu and prompt the user.
        System.out.println("Rock-Paper-Scissors");
        System.out.println("------------------");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");
        System.out.println("Enter your selection (1-3):");

        userChoice = input.nextInt();

        //Determine the user's selection.
        if (userChoice == 1) {
            userSelection = "Rock";
        }
        else if (userChoice == 2) {
            userSelection = "Paper";
        }
        else if (userChoice == 3) {
            userSelection = "Scissors";
        }
        else {
            System.out.println("Invalid selection.");
            input.close();
            return;
        }

        //Determine the computer's selection.
        if (computerChoice == 1) {
            computerSelection = "Rock";
        }
        else if (computerChoice == 2) {
            computerSelection = "Paper";
        }
        else {
            computerSelection = "Scissors";
        }

        // Display both selections.
        System.out.println();
        System.out.println("Computer selected: " + computerSelection);
        System.out.println("You selected: " + userSelection);

        // Compare the selections and determine the winner.
        if (userChoice == computerChoice) {
            System.out.println("Result: It's a tie!");
        }
        else if (userChoice == 1 && computerChoice == 3) {
            System.out.println("Result: You win!");
        }
        else if (userChoice == 2 && computerChoice == 1) {
            System.out.println("Result: You win!");
        }
        else if (userChoice == 3 && computerChoice == 2) {
            System.out.println("Result: You win!");
        }
        else {
            System.out.println("Result: The computer wins!");
        }

        input.close();
    }
}
