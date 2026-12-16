package leetcode.matrix.lc_3142_check_if_grid_satisfies_conditions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3142_CheckIfGridSatisfiesConditions_Approach1}.
 * Problem: Check if Grid Satisfies Conditions - https://leetcode.com/problems/check-if-grid-satisfies-conditions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3142_CheckIfGridSatisfiesConditions_Approach1Test {

    private final Solution3142_CheckIfGridSatisfiesConditions_Approach1 solution = new Solution3142_CheckIfGridSatisfiesConditions_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0,2],[1,0,2]]
        // Output: true
        int[][] grid = new int[][]{{1, 0, 2}, {1, 0, 2}};
        boolean expected = true;

        boolean actual = solution.satisfiesConditions(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1,1],[0,0,0]]
        // Output: false
        int[][] grid = new int[][]{{1, 1, 1}, {0, 0, 0}};
        boolean expected = false;

        boolean actual = solution.satisfiesConditions(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1],[2],[3]]
        // Output: false
        int[][] grid = new int[][]{{1}, {2}, {3}};
        boolean expected = false;

        boolean actual = solution.satisfiesConditions(grid);

        assertEquals(expected, actual);
    }
}
