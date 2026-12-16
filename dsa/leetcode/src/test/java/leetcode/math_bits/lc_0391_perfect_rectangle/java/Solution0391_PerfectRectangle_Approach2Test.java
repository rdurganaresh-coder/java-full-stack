package leetcode.math_bits.lc_0391_perfect_rectangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0391_PerfectRectangle_Approach2}.
 * Problem: Perfect Rectangle - https://leetcode.com/problems/perfect-rectangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0391_PerfectRectangle_Approach2Test {

    private final Solution0391_PerfectRectangle_Approach2 solution = new Solution0391_PerfectRectangle_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rectangles = [[1,1,3,3],[3,1,4,2],[3,2,4,4],[1,3,2,4],[2,3,3,4]]
        // Output: true
        int[][] rectangles = new int[][]{{1, 1, 3, 3}, {3, 1, 4, 2}, {3, 2, 4, 4}, {1, 3, 2, 4}, {2, 3, 3, 4}};
        boolean expected = true;

        boolean actual = solution.isRectangleCover(rectangles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rectangles = [[1,1,2,3],[1,3,2,4],[3,1,4,2],[3,2,4,4]]
        // Output: false
        int[][] rectangles = new int[][]{{1, 1, 2, 3}, {1, 3, 2, 4}, {3, 1, 4, 2}, {3, 2, 4, 4}};
        boolean expected = false;

        boolean actual = solution.isRectangleCover(rectangles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rectangles = [[1,1,3,3],[3,1,4,2],[1,3,2,4],[2,2,4,4]]
        // Output: false
        int[][] rectangles = new int[][]{{1, 1, 3, 3}, {3, 1, 4, 2}, {1, 3, 2, 4}, {2, 2, 4, 4}};
        boolean expected = false;

        boolean actual = solution.isRectangleCover(rectangles);

        assertEquals(expected, actual);
    }
}
