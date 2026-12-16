package leetcode.matrix.lc_3402_minimum_operations_to_make_columns_strictly_increasing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2}.
 * Problem: Minimum Operations to Make Columns Strictly Increasing - https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2Test {

    private final Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2 solution = new Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[3,2],[1,3],[3,4],[0,1]]
        // Output: 15
        int[][] grid = new int[][]{{3, 2}, {1, 3}, {3, 4}, {0, 1}};
        int expected = 15;

        int actual = solution.minimumOperations(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[3,2,1],[2,1,0],[1,2,3]]
        // Output: 12
        int[][] grid = new int[][]{{3, 2, 1}, {2, 1, 0}, {1, 2, 3}};
        int expected = 12;

        int actual = solution.minimumOperations(grid);

        assertEquals(expected, actual);
    }
}
