package leetcode.matrix.lc_1914_cyclically_rotating_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1914_CyclicallyRotatingAGrid_Approach1}.
 * Problem: Cyclically Rotating a Grid - https://leetcode.com/problems/cyclically-rotating-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1914_CyclicallyRotatingAGrid_Approach1Test {

    private final Solution1914_CyclicallyRotatingAGrid_Approach1 solution = new Solution1914_CyclicallyRotatingAGrid_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[40,10],[30,20]], k = 1
        // Output: [[10,20],[40,30]]
        int[][] grid = new int[][]{{40, 10}, {30, 20}};
        int k = 1;
        int[][] expected = new int[][]{{10, 20}, {40, 30}};

        int[][] actual = solution.rotateGrid(grid, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,2,3,4],[5,6,7,8],[9,10,11,12],[13,14,15,16]], k = 2
        // Output: [[3,4,8,12],[2,11,10,16],[1,7,6,15],[5,9,13,14]]
        int[][] grid = new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}};
        int k = 2;
        int[][] expected = new int[][]{{3, 4, 8, 12}, {2, 11, 10, 16}, {1, 7, 6, 15}, {5, 9, 13, 14}};

        int[][] actual = solution.rotateGrid(grid, k);

        assertArrayEquals(expected, actual);
    }
}
