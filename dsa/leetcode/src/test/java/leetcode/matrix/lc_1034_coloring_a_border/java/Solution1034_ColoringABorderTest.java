package leetcode.matrix.lc_1034_coloring_a_border.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1034_ColoringABorder}.
 * Problem: Coloring A Border - https://leetcode.com/problems/coloring-a-border/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1034_ColoringABorderTest {

    private final Solution1034_ColoringABorder solution = new Solution1034_ColoringABorder();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,1],[1,2]], row = 0, col = 0, color = 3
        // Output: [[3,3],[3,2]]
        int[][] grid = new int[][]{{1, 1}, {1, 2}};
        int row = 0;
        int col = 0;
        int color = 3;
        int[][] expected = new int[][]{{3, 3}, {3, 2}};

        int[][] actual = solution.colorBorder(grid, row, col, color);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,2,2],[2,3,2]], row = 0, col = 1, color = 3
        // Output: [[1,3,3],[2,3,3]]
        int[][] grid = new int[][]{{1, 2, 2}, {2, 3, 2}};
        int row = 0;
        int col = 1;
        int color = 3;
        int[][] expected = new int[][]{{1, 3, 3}, {2, 3, 3}};

        int[][] actual = solution.colorBorder(grid, row, col, color);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,1,1],[1,1,1],[1,1,1]], row = 1, col = 1, color = 2
        // Output: [[2,2,2],[2,1,2],[2,2,2]]
        int[][] grid = new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};
        int row = 1;
        int col = 1;
        int color = 2;
        int[][] expected = new int[][]{{2, 2, 2}, {2, 1, 2}, {2, 2, 2}};

        int[][] actual = solution.colorBorder(grid, row, col, color);

        assertArrayEquals(expected, actual);
    }
}
