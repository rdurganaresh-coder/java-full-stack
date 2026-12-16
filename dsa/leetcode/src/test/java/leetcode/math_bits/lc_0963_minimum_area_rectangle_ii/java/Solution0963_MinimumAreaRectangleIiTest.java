package leetcode.math_bits.lc_0963_minimum_area_rectangle_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0963_MinimumAreaRectangleIi}.
 * Problem: Minimum Area Rectangle II - https://leetcode.com/problems/minimum-area-rectangle-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0963_MinimumAreaRectangleIiTest {

    private final Solution0963_MinimumAreaRectangleIi solution = new Solution0963_MinimumAreaRectangleIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,2],[2,1],[1,0],[0,1]]
        // Output: 2.00000
        int[][] points = new int[][]{{1, 2}, {2, 1}, {1, 0}, {0, 1}};
        double expected = 2.0;

        double actual = solution.minAreaFreeRect(points);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[0,1],[2,1],[1,1],[1,0],[2,0]]
        // Output: 1.00000
        int[][] points = new int[][]{{0, 1}, {2, 1}, {1, 1}, {1, 0}, {2, 0}};
        double expected = 1.0;

        double actual = solution.minAreaFreeRect(points);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  points = [[0,3],[1,2],[3,1],[1,3],[2,1]]
        // Output: 0
        int[][] points = new int[][]{{0, 3}, {1, 2}, {3, 1}, {1, 3}, {2, 1}};
        double expected = 0.0;

        double actual = solution.minAreaFreeRect(points);

        assertEquals(expected, actual, 1e-5);
    }
}
