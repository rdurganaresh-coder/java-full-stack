package leetcode.dp.lc_3428_maximum_and_minimum_sums_of_at_most_size_k_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1}.
 * Problem: Maximum and Minimum Sums of at Most Size K Subsequences - https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1Test {

    private final Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1 solution = new Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3], k = 2
        // Output: 24
        int[] nums = new int[]{1, 2, 3};
        int k = 2;
        int expected = 24;

        int actual = solution.minMaxSums(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,0,6], k = 1
        // Output: 22
        int[] nums = new int[]{5, 0, 6};
        int k = 1;
        int expected = 22;

        int actual = solution.minMaxSums(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1], k = 2
        // Output: 12
        int[] nums = new int[]{1, 1, 1};
        int k = 2;
        int expected = 12;

        int actual = solution.minMaxSums(nums, k);

        assertEquals(expected, actual);
    }
}
