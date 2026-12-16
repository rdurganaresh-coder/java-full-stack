package leetcode.math_bits.lc_0939_minimum_area_rectangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0939_MinimumAreaRectangle}.
 * Problem: Minimum Area Rectangle - https://leetcode.com/problems/minimum-area-rectangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0939_MinimumAreaRectangleTest {

    private final Solution0939_MinimumAreaRectangle solution = new Solution0939_MinimumAreaRectangle();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,1],[1,3],[3,1],[3,3],[2,2]]
        // Output: 4
        int[][] points = new int[][]{{1, 1}, {1, 3}, {3, 1}, {3, 3}, {2, 2}};
        int expected = 4;

        int actual = solution.minAreaRect(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,1],[1,3],[3,1],[3,3],[4,1],[4,3]]
        // Output: 2
        int[][] points = new int[][]{{1, 1}, {1, 3}, {3, 1}, {3, 3}, {4, 1}, {4, 3}};
        int expected = 2;

        int actual = solution.minAreaRect(points);

        assertEquals(expected, actual);
    }
}
