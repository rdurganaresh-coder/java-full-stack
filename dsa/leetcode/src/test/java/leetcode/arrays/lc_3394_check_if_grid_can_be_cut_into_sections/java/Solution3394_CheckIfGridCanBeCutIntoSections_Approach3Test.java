package leetcode.arrays.lc_3394_check_if_grid_can_be_cut_into_sections.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3394_CheckIfGridCanBeCutIntoSections_Approach3}.
 * Problem: Check if Grid can be Cut into Sections - https://leetcode.com/problems/check-if-grid-can-be-cut-into-sections/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3394_CheckIfGridCanBeCutIntoSections_Approach3Test {

    private final Solution3394_CheckIfGridCanBeCutIntoSections_Approach3 solution = new Solution3394_CheckIfGridCanBeCutIntoSections_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, rectangles = [[1,0,5,2],[0,2,2,4],[3,2,5,3],[0,4,4,5]]
        // Output: true
        int n = 5;
        int[][] rectangles = new int[][]{{1, 0, 5, 2}, {0, 2, 2, 4}, {3, 2, 5, 3}, {0, 4, 4, 5}};
        boolean expected = true;

        boolean actual = solution.checkValidCuts(n, rectangles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, rectangles = [[0,0,1,1],[2,0,3,4],[0,2,2,3],[3,0,4,3]]
        // Output: true
        int n = 4;
        int[][] rectangles = new int[][]{{0, 0, 1, 1}, {2, 0, 3, 4}, {0, 2, 2, 3}, {3, 0, 4, 3}};
        boolean expected = true;

        boolean actual = solution.checkValidCuts(n, rectangles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, rectangles = [[0,2,2,4],[1,0,3,2],[2,2,3,4],[3,0,4,2],[3,2,4,4]]
        // Output: false
        int n = 4;
        int[][] rectangles = new int[][]{{0, 2, 2, 4}, {1, 0, 3, 2}, {2, 2, 3, 4}, {3, 0, 4, 2}, {3, 2, 4, 4}};
        boolean expected = false;

        boolean actual = solution.checkValidCuts(n, rectangles);

        assertEquals(expected, actual);
    }
}
