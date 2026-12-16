package leetcode.math_bits.lc_3128_right_triangles.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3128_RightTriangles}.
 * Problem: Right Triangles - https://leetcode.com/problems/right-triangles/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3128_RightTrianglesTest {

    private final Solution3128_RightTriangles solution = new Solution3128_RightTriangles();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,0],[0,1,1],[0,1,0]]
        // Output: 2
        int[][] grid = new int[][]{{0, 1, 0}, {0, 1, 1}, {0, 1, 0}};
        long expected = 2L;

        long actual = solution.numberOfRightTriangles(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0,0,0],[0,1,0,1],[1,0,0,0]]
        // Output: 0
        int[][] grid = new int[][]{{1, 0, 0, 0}, {0, 1, 0, 1}, {1, 0, 0, 0}};
        long expected = 0L;

        long actual = solution.numberOfRightTriangles(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,0,1],[1,0,0],[1,0,0]]
        // Output: 2
        int[][] grid = new int[][]{{1, 0, 1}, {1, 0, 0}, {1, 0, 0}};
        long expected = 2L;

        long actual = solution.numberOfRightTriangles(grid);

        assertEquals(expected, actual);
    }
}
