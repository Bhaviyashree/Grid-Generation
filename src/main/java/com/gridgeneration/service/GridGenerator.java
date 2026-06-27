package com.gridgeneration.service;

import java.util.concurrent.ThreadLocalRandom;

import com.gridgeneration.GridConstants;

/**
 * Builds random NxN grids filled with even integers.
 */
public final class GridGenerator {

    private GridGenerator() {
    }

    public static int[][] create(int size) {
        int[][] grid = new int[size][size];
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int minHalf = GridConstants.MIN_VALUE / 2;
        int maxHalf = GridConstants.MAX_VALUE / 2;

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                grid[row][col] = random.nextInt(minHalf, maxHalf + 1) * 2;
            }
        }
        return grid;
    }
}
