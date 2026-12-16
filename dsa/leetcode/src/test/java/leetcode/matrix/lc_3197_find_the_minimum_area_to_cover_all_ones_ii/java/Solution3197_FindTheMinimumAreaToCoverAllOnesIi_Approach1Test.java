package leetcode.matrix.lc_3197_find_the_minimum_area_to_cover_all_ones_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1}.
 * Problem: Find the Minimum Area to Cover All Ones II - https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1Test {

    private final Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1 solution = new Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0,1],[1,1,1]]
        // Output: 5
        int[][] grid = new int[][]{{1, 0, 1}, {1, 1, 1}};
        int expected = 5;

        int actual = solution.minimumSum(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0,1,0],[0,1,0,1]]
        // Output: 5
        int[][] grid = new int[][]{{1, 0, 1, 0}, {0, 1, 0, 1}};
        int expected = 5;

        int actual = solution.minimumSum(grid);

        assertEquals(expected, actual);
    }
}
