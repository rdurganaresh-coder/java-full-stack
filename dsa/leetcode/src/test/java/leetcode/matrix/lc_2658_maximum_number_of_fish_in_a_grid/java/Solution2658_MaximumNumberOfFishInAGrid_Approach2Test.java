package leetcode.matrix.lc_2658_maximum_number_of_fish_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2658_MaximumNumberOfFishInAGrid_Approach2}.
 * Problem: Maximum Number of Fish in a Grid - https://leetcode.com/problems/maximum-number-of-fish-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2658_MaximumNumberOfFishInAGrid_Approach2Test {

    private final Solution2658_MaximumNumberOfFishInAGrid_Approach2 solution = new Solution2658_MaximumNumberOfFishInAGrid_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,2,1,0],[4,0,0,3],[1,0,0,4],[0,3,2,0]]
        // Output: 7
        int[][] grid = new int[][]{{0, 2, 1, 0}, {4, 0, 0, 3}, {1, 0, 0, 4}, {0, 3, 2, 0}};
        int expected = 7;

        int actual = solution.findMaxFish(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0,0,0],[0,0,0,0],[0,0,0,0],[0,0,0,1]]
        // Output: 1
        int[][] grid = new int[][]{{1, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 1}};
        int expected = 1;

        int actual = solution.findMaxFish(grid);

        assertEquals(expected, actual);
    }
}
