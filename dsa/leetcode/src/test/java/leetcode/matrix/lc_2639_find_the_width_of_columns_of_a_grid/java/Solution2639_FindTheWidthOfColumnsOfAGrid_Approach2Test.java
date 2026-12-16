package leetcode.matrix.lc_2639_find_the_width_of_columns_of_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2}.
 * Problem: Find the Width of Columns of a Grid - https://leetcode.com/problems/find-the-width-of-columns-of-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2Test {

    private final Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2 solution = new Solution2639_FindTheWidthOfColumnsOfAGrid_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1],[22],[333]]
        // Output: [3]
        int[][] grid = new int[][]{{1}, {22}, {333}};
        int[] expected = new int[]{3};

        int[] actual = solution.findColumnWidth(grid);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[-15,1,3],[15,7,12],[5,6,-2]]
        // Output: [3,1,2]
        int[][] grid = new int[][]{{-15, 1, 3}, {15, 7, 12}, {5, 6, -2}};
        int[] expected = new int[]{3, 1, 2};

        int[] actual = solution.findColumnWidth(grid);

        assertArrayEquals(expected, actual);
    }
}
