/*
* Name: Lisa Raible
* Date: December 18, 2026
* Assignment: Module 3.2
* Description: Display a number pyramid using nested for loops.
*/

public class NumberPyramid {
    public static void main(String[] args) {

        // Create seven rows
        for (int row = 1; row <= 7; row++) {
            String line = "";
            int number = 1;
            int spaces = 13 - (row -1) * 2;

            // Remove leading spaces from the last row
            if (row == 7) {
                spaces = 0;
            }

            // Add spaces before the numbers
            for (int space = 0; space < spaces; space++) {
                line += " ";
            }

            //Increase the numbers
            for (int column = 1; column < row; column++) {
                line += number + " ";
                number *= 2;
            }

            //Decrease the numbers
            for (int column = row; column >= 1; column--) {
                line += number + " ";
                number /= 2;
            }

            //Allign the @ symbols
            for (int space = line.length(); space < 31; space++) {
                line += " ";
            }

            System.out.println(line + "@");
        }
    }
}