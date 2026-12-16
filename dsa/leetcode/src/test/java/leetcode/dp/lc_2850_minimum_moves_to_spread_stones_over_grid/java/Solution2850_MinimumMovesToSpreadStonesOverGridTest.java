package leetcode.dp.lc_2850_minimum_moves_to_spread_stones_over_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2850_MinimumMovesToSpreadStonesOverGrid}.
 * Problem: Minimum Moves to Spread Stones Over Grid - https://leetcode.com/problems/minimum-moves-to-spread-stones-over-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2850_MinimumMovesToSpreadStonesOverGridTest {

    private final Solution2850_MinimumMovesToSpreadStonesOverGrid solution = new Solution2850_MinimumMovesToSpreadStonesOverGrid();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,1,0],[1,1,1],[1,2,1]]
        // Output: 3
        int[][] grid = new int[][]{{1, 1, 0}, {1, 1, 1}, {1, 2, 1}};
        int expected = 3;

        int actual = solution.minimumMoves(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,3,0],[1,0,0],[1,0,3]]
        // Output: 4
        int[][] grid = new int[][]{{1, 3, 0}, {1, 0, 0}, {1, 0, 3}};
        int expected = 4;

        int actual = solution.minimumMoves(grid);

        assertEquals(expected, actual);
    }
}
