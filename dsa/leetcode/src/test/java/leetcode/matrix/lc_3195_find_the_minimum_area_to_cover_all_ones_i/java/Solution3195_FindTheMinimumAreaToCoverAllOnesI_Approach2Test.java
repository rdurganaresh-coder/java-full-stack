package leetcode.matrix.lc_3195_find_the_minimum_area_to_cover_all_ones_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2}.
 * Problem: Find the Minimum Area to Cover All Ones I - https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2Test {

    private final Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2 solution = new Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,0],[1,0,1]]
        // Output: 6
        int[][] grid = new int[][]{{0, 1, 0}, {1, 0, 1}};
        int expected = 6;

        int actual = solution.minimumArea(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0],[0,0]]
        // Output: 1
        int[][] grid = new int[][]{{1, 0}, {0, 0}};
        int expected = 1;

        int actual = solution.minimumArea(grid);

        assertEquals(expected, actual);
    }
}
