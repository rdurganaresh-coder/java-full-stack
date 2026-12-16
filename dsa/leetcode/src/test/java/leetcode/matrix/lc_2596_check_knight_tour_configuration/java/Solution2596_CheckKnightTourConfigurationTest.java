package leetcode.matrix.lc_2596_check_knight_tour_configuration.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2596_CheckKnightTourConfiguration}.
 * Problem: Check Knight Tour Configuration - https://leetcode.com/problems/check-knight-tour-configuration/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2596_CheckKnightTourConfigurationTest {

    private final Solution2596_CheckKnightTourConfiguration solution = new Solution2596_CheckKnightTourConfiguration();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,11,16,5,20],[17,4,19,10,15],[12,1,8,21,6],[3,18,23,14,9],[24,13,2,7,22]]
        // Output: true
        int[][] grid = new int[][]{{0, 11, 16, 5, 20}, {17, 4, 19, 10, 15}, {12, 1, 8, 21, 6}, {3, 18, 23, 14, 9}, {24, 13, 2, 7, 22}};
        boolean expected = true;

        boolean actual = solution.checkValidGrid(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,3,6],[5,8,1],[2,7,4]]
        // Output: false
        int[][] grid = new int[][]{{0, 3, 6}, {5, 8, 1}, {2, 7, 4}};
        boolean expected = false;

        boolean actual = solution.checkValidGrid(grid);

        assertEquals(expected, actual);
    }
}
