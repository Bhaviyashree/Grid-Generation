import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public final class GridAnalyzer {

    private static final int MIN_GRID_SIZE = 1;
    private static final int MIN_VALUE = 2;
    private static final int MAX_VALUE = 20;

    private GridAnalyzer() {
 
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int size = promptForGridSize(scanner);
            int[][] grid = buildGrid(size);

            System.out.println();
            System.out.println("Generated 2D array:");
            printIndexedGrid(grid, Integer.MIN_VALUE);

            int selection = promptForSelection(scanner);
            long occurrences = countOccurrences(grid, selection);

            System.out.println();
            System.out.printf("Array with %d highlighted:%n", selection);
            printIndexedGrid(grid, selection);

            System.out.println();
            System.out.printf("Number %d appeared %d time(s)%n", selection, occurrences);
        }
    }

    private static int promptForGridSize(Scanner scanner) {
        while (true) {
            System.out.print("[Enter array size (for NxN array): ");
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= MIN_GRID_SIZE) {
                    return value;
                }
                System.out.printf("Please enter an integer >= %d.%n", MIN_GRID_SIZE);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid entry. Please enter a valid integer.");
            }
        }
    }

    private static int promptForSelection(Scanner scanner) {
        while (true) {
            System.out.printf("Enter a number to highlight (even number %d-%d): ", MIN_VALUE, MAX_VALUE);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= MIN_VALUE && value <= MAX_VALUE) {
                    if (value % 2 == 0) {
                        return value;
                    }
                    System.out.println("Please enter an even number (only even numbers exist in the grid).");
                } else {
                    System.out.printf("Number must be between %d and %d.%n", MIN_VALUE, MAX_VALUE);
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid entry. Please enter a valid integer.");
            }
        }
    }

    private static int[][] buildGrid(int size) {
        int[][] grid = new int[size][size];
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                grid[row][col] = random.nextInt(MIN_VALUE / 2, MAX_VALUE / 2 + 1) * 2;
            }
        }
        return grid;
    }

    private static void printIndexedGrid(int[][] grid, int highlightValue) {
        int size = grid.length;

        System.out.print("   ");
        for (int col = 0; col < size; col++) {
            System.out.printf("%02d ", col);
        }
        System.out.println();

        printBorderLine(size);

        for (int row = 0; row < size; row++) {
            System.out.printf("%02d ", row);
            for (int col = 0; col < size; col++) {
                int cell = grid[row][col];
                boolean highlight = cell == highlightValue;
                System.out.print("|");
                System.out.print(formatCell(cell, highlight));
            }
            System.out.println("|");
            printBorderLine(size);
        }
    }

    private static void printBorderLine(int size) {
        System.out.print("   ");
        for (int col = 0; col < size; col++) {
            System.out.print("+---");
        }
        System.out.println("+");
    }

    private static String formatCell(int value, boolean highlight) {
        if (highlight) {
            return String.format("[%2d]", value);
        }
        return String.format(" %2d ", value);
    }

    private static long countOccurrences(int[][] grid, int target) {
        long count = 0;
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == target) {
                    count++;
                }
            }
        }
        return count;
    }
}
