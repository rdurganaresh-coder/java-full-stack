package leetcode.matrix.lc_1391_check_if_there_is_a_valid_path_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1}.
 * Problem: Check if There is a Valid Path in a Grid - https://leetcode.com/problems/check-if-there-is-a-valid-path-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1Test {

    private final Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1 solution = new Solution1391_CheckIfThereIsAValidPathInAGrid_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[2,4,3],[6,5,2]]
        // Output: true
        int[][] grid = new int[][]{{2, 4, 3}, {6, 5, 2}};
        boolean expected = true;

        boolean actual = solution.hasValidPath(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,2,1],[1,2,1]]
        // Output: false
        int[][] grid = new int[][]{{1, 2, 1}, {1, 2, 1}};
        boolean expected = false;

        boolean actual = solution.hasValidPath(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,1,2]]
        // Output: false
        int[][] grid = new int[][]{{1, 1, 2}};
        boolean expected = false;

        boolean actual = solution.hasValidPath(grid);

        assertEquals(expected, actual);
    }
}
