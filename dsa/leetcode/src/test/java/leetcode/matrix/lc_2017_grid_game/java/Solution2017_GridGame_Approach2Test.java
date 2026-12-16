package leetcode.matrix.lc_2017_grid_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2017_GridGame_Approach2}.
 * Problem: Grid Game - https://leetcode.com/problems/grid-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2017_GridGame_Approach2Test {

    private final Solution2017_GridGame_Approach2 solution = new Solution2017_GridGame_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[2,5,4],[1,5,1]]
        // Output: 4
        int[][] grid = new int[][]{{2, 5, 4}, {1, 5, 1}};
        long expected = 4L;

        long actual = solution.gridGame(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[3,3,1],[8,5,2]]
        // Output: 4
        int[][] grid = new int[][]{{3, 3, 1}, {8, 5, 2}};
        long expected = 4L;

        long actual = solution.gridGame(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,3,1,15],[1,3,3,1]]
        // Output: 7
        int[][] grid = new int[][]{{1, 3, 1, 15}, {1, 3, 3, 1}};
        long expected = 7L;

        long actual = solution.gridGame(grid);

        assertEquals(expected, actual);
    }
}
