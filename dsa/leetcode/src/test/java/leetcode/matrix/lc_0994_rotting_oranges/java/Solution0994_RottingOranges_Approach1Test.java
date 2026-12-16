package leetcode.matrix.lc_0994_rotting_oranges.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0994_RottingOranges_Approach1}.
 * Problem: Rotting Oranges - https://leetcode.com/problems/rotting-oranges/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0994_RottingOranges_Approach1Test {

    private final Solution0994_RottingOranges_Approach1 solution = new Solution0994_RottingOranges_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[2,1,1],[1,1,0],[0,1,1]]
        // Output: 4
        int[][] grid = new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        int expected = 4;

        int actual = solution.orangesRotting(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[2,1,1],[0,1,1],[1,0,1]]
        // Output: -1
        int[][] grid = new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}};
        int expected = -1;

        int actual = solution.orangesRotting(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[0,2]]
        // Output: 0
        int[][] grid = new int[][]{{0, 2}};
        int expected = 0;

        int actual = solution.orangesRotting(grid);

        assertEquals(expected, actual);
    }
}
