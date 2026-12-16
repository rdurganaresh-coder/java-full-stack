package leetcode.matrix.lc_1536_minimum_swaps_to_arrange_a_binary_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3}.
 * Problem: Minimum Swaps to Arrange a Binary Grid - https://leetcode.com/problems/minimum-swaps-to-arrange-a-binary-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3Test {

    private final Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3 solution = new Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,0,1],[1,1,0],[1,0,0]]
        // Output: 3
        int[][] grid = new int[][]{{0, 0, 1}, {1, 1, 0}, {1, 0, 0}};
        int expected = 3;

        int actual = solution.minSwaps(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1,1,0],[0,1,1,0],[0,1,1,0],[0,1,1,0]]
        // Output: -1
        int[][] grid = new int[][]{{0, 1, 1, 0}, {0, 1, 1, 0}, {0, 1, 1, 0}, {0, 1, 1, 0}};
        int expected = -1;

        int actual = solution.minSwaps(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,0,0],[1,1,0],[1,1,1]]
        // Output: 0
        int[][] grid = new int[][]{{1, 0, 0}, {1, 1, 0}, {1, 1, 1}};
        int expected = 0;

        int actual = solution.minSwaps(grid);

        assertEquals(expected, actual);
    }
}
