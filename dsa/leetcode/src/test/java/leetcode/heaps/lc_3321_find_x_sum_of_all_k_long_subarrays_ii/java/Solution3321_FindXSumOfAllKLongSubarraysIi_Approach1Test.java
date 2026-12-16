package leetcode.heaps.lc_3321_find_x_sum_of_all_k_long_subarrays_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1}.
 * Problem: Find X-Sum of All K-Long Subarrays II - https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1Test {

    private final Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1 solution = new Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,2,2,3,4,2,3], k = 6, x = 2
        // Output: [6,10,12]
        int[] nums = new int[]{1, 1, 2, 2, 3, 4, 2, 3};
        int k = 6;
        int x = 2;
        long[] expected = new long[]{6L, 10L, 12L};

        long[] actual = solution.findXSum(nums, k, x);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,8,7,8,7,5], k = 2, x = 2
        // Output: [11,15,15,15,12]
        int[] nums = new int[]{3, 8, 7, 8, 7, 5};
        int k = 2;
        int x = 2;
        long[] expected = new long[]{11L, 15L, 15L, 15L, 12L};

        long[] actual = solution.findXSum(nums, k, x);

        assertArrayEquals(expected, actual);
    }
}
