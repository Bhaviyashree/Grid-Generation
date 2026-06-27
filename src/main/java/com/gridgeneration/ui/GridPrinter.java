package com.gridgeneration.ui;

/**
 * Renders a 2D grid with row/column indices and optional cell highlighting.
 */
public final class GridPrinter {

    private GridPrinter() {
    }

    public static void print(int[][] grid, int highlightValue) {
        int size = grid.length;

        printColumnHeaders(size);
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

    private static void printColumnHeaders(int size) {
        System.out.print("   ");
        for (int col = 0; col < size; col++) {
            System.out.printf("%02d ", col);
        }
        System.out.println();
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
}
