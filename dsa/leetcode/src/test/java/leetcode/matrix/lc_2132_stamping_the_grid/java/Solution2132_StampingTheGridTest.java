package leetcode.matrix.lc_2132_stamping_the_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2132_StampingTheGrid}.
 * Problem: Stamping the Grid - https://leetcode.com/problems/stamping-the-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2132_StampingTheGridTest {

    private final Solution2132_StampingTheGrid solution = new Solution2132_StampingTheGrid();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0,0,0],[1,0,0,0],[1,0,0,0],[1,0,0,0],[1,0,0,0]], stampHeight = 4, stampWidth = 3
        // Output: true
        int[][] grid = new int[][]{{1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}};
        int stampHeight = 4;
        int stampWidth = 3;
        boolean expected = true;

        boolean actual = solution.possibleToStamp(grid, stampHeight, stampWidth);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0,0,0],[0,1,0,0],[0,0,1,0],[0,0,0,1]], stampHeight = 2, stampWidth = 2
        // Output: false
        int[][] grid = new int[][]{{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}};
        int stampHeight = 2;
        int stampWidth = 2;
        boolean expected = false;

        boolean actual = solution.possibleToStamp(grid, stampHeight, stampWidth);

        assertEquals(expected, actual);
    }
}
