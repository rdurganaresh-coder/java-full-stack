package leetcode.arrays.lc_1001_grid_illumination.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1001_GridIllumination}.
 * Problem: Grid Illumination - https://leetcode.com/problems/grid-illumination/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1001_GridIlluminationTest {

    private final Solution1001_GridIllumination solution = new Solution1001_GridIllumination();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, lamps = [[0,0],[4,4]], queries = [[1,1],[1,0]]
        // Output: [1,0]
        int n = 5;
        int[][] lamps = new int[][]{{0, 0}, {4, 4}};
        int[][] queries = new int[][]{{1, 1}, {1, 0}};
        int[] expected = new int[]{1, 0};

        int[] actual = solution.gridIllumination(n, lamps, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, lamps = [[0,0],[4,4]], queries = [[1,1],[1,1]]
        // Output: [1,1]
        int n = 5;
        int[][] lamps = new int[][]{{0, 0}, {4, 4}};
        int[][] queries = new int[][]{{1, 1}, {1, 1}};
        int[] expected = new int[]{1, 1};

        int[] actual = solution.gridIllumination(n, lamps, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, lamps = [[0,0],[0,4]], queries = [[0,4],[0,1],[1,4]]
        // Output: [1,1,0]
        int n = 5;
        int[][] lamps = new int[][]{{0, 0}, {0, 4}};
        int[][] queries = new int[][]{{0, 4}, {0, 1}, {1, 4}};
        int[] expected = new int[]{1, 1, 0};

        int[] actual = solution.gridIllumination(n, lamps, queries);

        assertArrayEquals(expected, actual);
    }
}
