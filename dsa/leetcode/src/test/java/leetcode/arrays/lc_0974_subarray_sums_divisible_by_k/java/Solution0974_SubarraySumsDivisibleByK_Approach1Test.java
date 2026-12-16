package leetcode.arrays.lc_0974_subarray_sums_divisible_by_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0974_SubarraySumsDivisibleByK_Approach1}.
 * Problem: Subarray Sums Divisible by K - https://leetcode.com/problems/subarray-sums-divisible-by-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0974_SubarraySumsDivisibleByK_Approach1Test {

    private final Solution0974_SubarraySumsDivisibleByK_Approach1 solution = new Solution0974_SubarraySumsDivisibleByK_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,5,0,-2,-3,1], k = 5
        // Output: 7
        int[] nums = new int[]{4, 5, 0, -2, -3, 1};
        int k = 5;
        int expected = 7;

        int actual = solution.subarraysDivByK(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5], k = 9
        // Output: 0
        int[] nums = new int[]{5};
        int k = 9;
        int expected = 0;

        int actual = solution.subarraysDivByK(nums, k);

        assertEquals(expected, actual);
    }
}
