package com.gridgeneration.service;

/**
 * Counts and analyzes values inside a grid.
 */
public final class GridStatistics {

    private GridStatistics() {
    }

    public static long countOccurrences(int[][] grid, int target) {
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
