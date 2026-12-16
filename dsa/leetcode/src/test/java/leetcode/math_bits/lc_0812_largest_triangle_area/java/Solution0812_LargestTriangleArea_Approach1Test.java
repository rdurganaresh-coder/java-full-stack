package leetcode.math_bits.lc_0812_largest_triangle_area.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0812_LargestTriangleArea_Approach1}.
 * Problem: Largest Triangle Area - https://leetcode.com/problems/largest-triangle-area/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0812_LargestTriangleArea_Approach1Test {

    private final Solution0812_LargestTriangleArea_Approach1 solution = new Solution0812_LargestTriangleArea_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[0,0],[0,1],[1,0],[0,2],[2,0]]
        // Output: 2.00000
        int[][] points = new int[][]{{0, 0}, {0, 1}, {1, 0}, {0, 2}, {2, 0}};
        double expected = 2.0;

        double actual = solution.largestTriangleArea(points);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,0],[0,0],[0,1]]
        // Output: 0.50000
        int[][] points = new int[][]{{1, 0}, {0, 0}, {0, 1}};
        double expected = 0.5;

        double actual = solution.largestTriangleArea(points);

        assertEquals(expected, actual, 1e-5);
    }
}
