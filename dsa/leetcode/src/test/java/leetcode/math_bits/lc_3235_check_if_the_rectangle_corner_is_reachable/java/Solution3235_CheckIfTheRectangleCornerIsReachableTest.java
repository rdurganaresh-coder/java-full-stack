package leetcode.math_bits.lc_3235_check_if_the_rectangle_corner_is_reachable.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3235_CheckIfTheRectangleCornerIsReachable}.
 * Problem: Check if the Rectangle Corner Is Reachable - https://leetcode.com/problems/check-if-the-rectangle-corner-is-reachable/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3235_CheckIfTheRectangleCornerIsReachableTest {

    private final Solution3235_CheckIfTheRectangleCornerIsReachable solution = new Solution3235_CheckIfTheRectangleCornerIsReachable();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  xCorner = 3, yCorner = 4, circles = [[2,1,1]]
        // Output: true
        int xCorner = 3;
        int yCorner = 4;
        int[][] circles = new int[][]{{2, 1, 1}};
        boolean expected = true;

        boolean actual = solution.canReachCorner(xCorner, yCorner, circles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  xCorner = 3, yCorner = 3, circles = [[1,1,2]]
        // Output: false
        int xCorner = 3;
        int yCorner = 3;
        int[][] circles = new int[][]{{1, 1, 2}};
        boolean expected = false;

        boolean actual = solution.canReachCorner(xCorner, yCorner, circles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  xCorner = 3, yCorner = 3, circles = [[2,1,1],[1,2,1]]
        // Output: false
        int xCorner = 3;
        int yCorner = 3;
        int[][] circles = new int[][]{{2, 1, 1}, {1, 2, 1}};
        boolean expected = false;

        boolean actual = solution.canReachCorner(xCorner, yCorner, circles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  xCorner = 4, yCorner = 4, circles = [[5,5,1]]
        // Output: true
        int xCorner = 4;
        int yCorner = 4;
        int[][] circles = new int[][]{{5, 5, 1}};
        boolean expected = true;

        boolean actual = solution.canReachCorner(xCorner, yCorner, circles);

        assertEquals(expected, actual);
    }
}
