package leetcode.matrix.lc_2033_minimum_operations_to_make_a_uni_value_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1}.
 * Problem: Minimum Operations to Make a Uni-Value Grid - https://leetcode.com/problems/minimum-operations-to-make-a-uni-value-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1Test {

    private final Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1 solution = new Solution2033_MinimumOperationsToMakeAUniValueGrid_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[2,4],[6,8]], x = 2
        // Output: 4
        int[][] grid = new int[][]{{2, 4}, {6, 8}};
        int x = 2;
        int expected = 4;

        int actual = solution.minOperations(grid, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,5],[2,3]], x = 1
        // Output: 5
        int[][] grid = new int[][]{{1, 5}, {2, 3}};
        int x = 1;
        int expected = 5;

        int actual = solution.minOperations(grid, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,2],[3,4]], x = 2
        // Output: -1
        int[][] grid = new int[][]{{1, 2}, {3, 4}};
        int x = 2;
        int expected = -1;

        int actual = solution.minOperations(grid, x);

        assertEquals(expected, actual);
    }
}
