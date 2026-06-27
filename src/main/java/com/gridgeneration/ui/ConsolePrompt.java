package com.gridgeneration.ui;

import java.util.Scanner;

import com.gridgeneration.GridConstants;

/**
 * Reads and validates interactive console input from the user.
 */
public final class ConsolePrompt {

    private ConsolePrompt() {
    }

    public static int readGridSize(Scanner scanner) {
        while (true) {
            System.out.print("[Enter array size (for NxN array): ");
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= GridConstants.MIN_GRID_SIZE) {
                    return value;
                }
                System.out.printf("Please enter an integer >= %d.%n", GridConstants.MIN_GRID_SIZE);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid entry. Please enter a valid integer.");
            }
        }
    }

    public static int readHighlightValue(Scanner scanner) {
        while (true) {
            System.out.printf(
                    "Enter a number to highlight (even number %d-%d): ",
                    GridConstants.MIN_VALUE,
                    GridConstants.MAX_VALUE);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= GridConstants.MIN_VALUE && value <= GridConstants.MAX_VALUE) {
                    if (value % 2 == 0) {
                        return value;
                    }
                    System.out.println("Please enter an even number (only even numbers exist in the grid).");
                } else {
                    System.out.printf(
                            "Number must be between %d and %d.%n",
                            GridConstants.MIN_VALUE,
                            GridConstants.MAX_VALUE);
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid entry. Please enter a valid integer.");
            }
        }
    }
}
