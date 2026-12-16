package leetcode.math_bits.lc_2447_number_of_subarrays_with_gcd_equal_to_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2}.
 * Problem: Number of Subarrays With GCD Equal to K - https://leetcode.com/problems/number-of-subarrays-with-gcd-equal-to-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2Test {

    private final Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2 solution = new Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [9,3,1,2,6,3], k = 3
        // Output: 4
        int[] nums = new int[]{9, 3, 1, 2, 6, 3};
        int k = 3;
        int expected = 4;

        int actual = solution.subarrayGCD(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4], k = 7
        // Output: 0
        int[] nums = new int[]{4};
        int k = 7;
        int expected = 0;

        int actual = solution.subarrayGCD(nums, k);

        assertEquals(expected, actual);
    }
}
