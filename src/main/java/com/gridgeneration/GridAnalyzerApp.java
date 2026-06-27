package com.gridgeneration;

import java.util.Scanner;

import com.gridgeneration.service.GridGenerator;
import com.gridgeneration.service.GridStatistics;
import com.gridgeneration.ui.ConsolePrompt;
import com.gridgeneration.ui.GridPrinter;

/**
 * Entry point for the Grid Generation console application.
 */
public final class GridAnalyzerApp {

    private GridAnalyzerApp() {
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int size = ConsolePrompt.readGridSize(scanner);
            int[][] grid = GridGenerator.create(size);

            System.out.println();
            System.out.println("Generated 2D array:");
            GridPrinter.print(grid, Integer.MIN_VALUE);

            int selection = ConsolePrompt.readHighlightValue(scanner);
            long occurrences = GridStatistics.countOccurrences(grid, selection);

            System.out.println();
            System.out.printf("Array with %d highlighted:%n", selection);
            GridPrinter.print(grid, selection);

            System.out.println();
            System.out.printf("Number %d appeared %d time(s)%n", selection, occurrences);
        }
    }
}
