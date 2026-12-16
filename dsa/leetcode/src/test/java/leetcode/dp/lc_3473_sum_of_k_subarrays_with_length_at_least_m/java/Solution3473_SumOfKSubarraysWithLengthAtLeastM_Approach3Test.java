package leetcode.dp.lc_3473_sum_of_k_subarrays_with_length_at_least_m.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3}.
 * Problem: Sum of K Subarrays With Length at Least M - https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3Test {

    private final Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3 solution = new Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,-1,3,3,4], k = 2, m = 2
        // Output: 13
        int[] nums = new int[]{1, 2, -1, 3, 3, 4};
        int K = 2;
        int m = 2;
        int expected = 13;

        int actual = solution.maxSum(nums, K, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-10,3,-1,-2], k = 4, m = 1
        // Output: -10
        int[] nums = new int[]{-10, 3, -1, -2};
        int K = 4;
        int m = 1;
        int expected = -10;

        int actual = solution.maxSum(nums, K, m);

        assertEquals(expected, actual);
    }
}
