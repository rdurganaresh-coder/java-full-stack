package leetcode.heaps.lc_3462_maximum_sum_with_at_most_k_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3462_MaximumSumWithAtMostKElements_Approach1}.
 * Problem: Maximum Sum With at Most K Elements - https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3462_MaximumSumWithAtMostKElements_Approach1Test {

    private final Solution3462_MaximumSumWithAtMostKElements_Approach1 solution = new Solution3462_MaximumSumWithAtMostKElements_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2],[3,4]], limits = [1,2], k = 2
        // Output: 7
        int[][] grid = new int[][]{{1, 2}, {3, 4}};
        int[] limits = new int[]{1, 2};
        int k = 2;
        long expected = 7L;

        long actual = solution.maxSum(grid, limits, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[5,3,7],[8,2,6]], limits = [2,2], k = 3
        // Output: 21
        int[][] grid = new int[][]{{5, 3, 7}, {8, 2, 6}};
        int[] limits = new int[]{2, 2};
        int k = 3;
        long expected = 21L;

        long actual = solution.maxSum(grid, limits, k);

        assertEquals(expected, actual);
    }
}
