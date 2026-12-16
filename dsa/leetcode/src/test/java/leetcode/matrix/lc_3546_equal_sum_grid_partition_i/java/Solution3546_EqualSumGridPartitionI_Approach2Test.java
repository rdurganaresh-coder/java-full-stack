package leetcode.matrix.lc_3546_equal_sum_grid_partition_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3546_EqualSumGridPartitionI_Approach2}.
 * Problem: Equal Sum Grid Partition I - https://leetcode.com/problems/equal-sum-grid-partition-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3546_EqualSumGridPartitionI_Approach2Test {

    private final Solution3546_EqualSumGridPartitionI_Approach2 solution = new Solution3546_EqualSumGridPartitionI_Approach2();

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
        // Input:  grid = [[1,3],[2,4]]
        // Output: false
        int[][] grid = new int[][]{{1, 3}, {2, 4}};
        boolean expected = false;

        boolean actual = solution.canPartitionGrid(grid);

        assertEquals(expected, actual);
    }
}
