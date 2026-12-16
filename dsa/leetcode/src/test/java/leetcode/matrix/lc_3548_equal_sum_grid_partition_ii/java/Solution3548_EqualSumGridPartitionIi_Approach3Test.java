package leetcode.matrix.lc_3548_equal_sum_grid_partition_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3548_EqualSumGridPartitionIi_Approach3}.
 * Problem: Equal Sum Grid Partition II - https://leetcode.com/problems/equal-sum-grid-partition-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3548_EqualSumGridPartitionIi_Approach3Test {

    private final Solution3548_EqualSumGridPartitionIi_Approach3 solution = new Solution3548_EqualSumGridPartitionIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,4],[2,3]]
        // Output: true
        int[][] grid = new int[][]{{1, 4}, {2, 3}};
        boolean expected = true;

        boolean actual = solution.canPartitionGrid(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,2],[3,4]]
        // Output: true
        int[][] grid = new int[][]{{1, 2}, {3, 4}};
        boolean expected = true;

        boolean actual = solution.canPartitionGrid(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,2,4],[2,3,5]]
        // Output: false
        int[][] grid = new int[][]{{1, 2, 4}, {2, 3, 5}};
        boolean expected = false;

        boolean actual = solution.canPartitionGrid(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  grid = [[4,1,8],[3,2,6]]
        // Output: false
        int[][] grid = new int[][]{{4, 1, 8}, {3, 2, 6}};
        boolean expected = false;

        boolean actual = solution.canPartitionGrid(grid);

        assertEquals(expected, actual);
    }
}
