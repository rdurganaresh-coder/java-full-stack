package leetcode.arrays.lc_1589_maximum_sum_obtained_of_any_permutation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1}.
 * Problem: Maximum Sum Obtained of Any Permutation - https://leetcode.com/problems/maximum-sum-obtained-of-any-permutation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1Test {

    private final Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1 solution = new Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5], requests = [[1,3],[0,1]]
        // Output: 19
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int[][] requests = new int[][]{{1, 3}, {0, 1}};
        int expected = 19;

        int actual = solution.maxSumRangeQuery(nums, requests);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5,6], requests = [[0,1]]
        // Output: 11
        int[] nums = new int[]{1, 2, 3, 4, 5, 6};
        int[][] requests = new int[][]{{0, 1}};
        int expected = 11;

        int actual = solution.maxSumRangeQuery(nums, requests);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4,5,10], requests = [[0,2],[1,3],[1,1]]
        // Output: 47
        int[] nums = new int[]{1, 2, 3, 4, 5, 10};
        int[][] requests = new int[][]{{0, 2}, {1, 3}, {1, 1}};
        int expected = 47;

        int actual = solution.maxSumRangeQuery(nums, requests);

        assertEquals(expected, actual);
    }
}
