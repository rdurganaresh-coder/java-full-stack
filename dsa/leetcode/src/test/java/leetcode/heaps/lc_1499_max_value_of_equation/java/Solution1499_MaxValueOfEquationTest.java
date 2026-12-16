package leetcode.heaps.lc_1499_max_value_of_equation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1499_MaxValueOfEquation}.
 * Problem: Max Value of Equation - https://leetcode.com/problems/max-value-of-equation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1499_MaxValueOfEquationTest {

    private final Solution1499_MaxValueOfEquation solution = new Solution1499_MaxValueOfEquation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,3],[2,0],[5,10],[6,-10]], k = 1
        // Output: 4
        int[][] points = new int[][]{{1, 3}, {2, 0}, {5, 10}, {6, -10}};
        int k = 1;
        int expected = 4;

        int actual = solution.findMaxValueOfEquation(points, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[0,0],[3,0],[9,2]], k = 3
        // Output: 3
        int[][] points = new int[][]{{0, 0}, {3, 0}, {9, 2}};
        int k = 3;
        int expected = 3;

        int actual = solution.findMaxValueOfEquation(points, k);

        assertEquals(expected, actual);
    }
}
