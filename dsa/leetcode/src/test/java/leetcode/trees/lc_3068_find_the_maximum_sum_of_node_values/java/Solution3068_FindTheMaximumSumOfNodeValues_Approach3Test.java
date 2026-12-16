package leetcode.trees.lc_3068_find_the_maximum_sum_of_node_values.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3068_FindTheMaximumSumOfNodeValues_Approach3}.
 * Problem: Find the Maximum Sum of Node Values - https://leetcode.com/problems/find-the-maximum-sum-of-node-values/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3068_FindTheMaximumSumOfNodeValues_Approach3Test {

    private final Solution3068_FindTheMaximumSumOfNodeValues_Approach3 solution = new Solution3068_FindTheMaximumSumOfNodeValues_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1], k = 3, edges = [[0,1],[0,2]]
        // Output: 6
        int[] nums = new int[]{1, 2, 1};
        int k = 3;
        int[][] edges = new int[][]{{0, 1}, {0, 2}};
        long expected = 6L;

        long actual = solution.maximumValueSum(nums, k, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3], k = 7, edges = [[0,1]]
        // Output: 9
        int[] nums = new int[]{2, 3};
        int k = 7;
        int[][] edges = new int[][]{{0, 1}};
        long expected = 9L;

        long actual = solution.maximumValueSum(nums, k, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [7,7,7,7,7,7], k = 3, edges = [[0,1],[0,2],[0,3],[0,4],[0,5]]
        // Output: 42
        int[] nums = new int[]{7, 7, 7, 7, 7, 7};
        int k = 3;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {0, 3}, {0, 4}, {0, 5}};
        long expected = 42L;

        long actual = solution.maximumValueSum(nums, k, edges);

        assertEquals(expected, actual);
    }
}
