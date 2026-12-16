package leetcode.arrays.lc_2918_minimum_equal_sum_of_two_arrays_after_replacing_zeros.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1}.
 * Problem: Minimum Equal Sum of Two Arrays After Replacing Zeros - https://leetcode.com/problems/minimum-equal-sum-of-two-arrays-after-replacing-zeros/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1Test {

    private final Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1 solution = new Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [3,2,0,1,0], nums2 = [6,5,0]
        // Output: 12
        int[] nums1 = new int[]{3, 2, 0, 1, 0};
        int[] nums2 = new int[]{6, 5, 0};
        long expected = 12L;

        long actual = solution.minSum(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [2,0,2,0], nums2 = [1,4]
        // Output: -1
        int[] nums1 = new int[]{2, 0, 2, 0};
        int[] nums2 = new int[]{1, 4};
        long expected = -1L;

        long actual = solution.minSum(nums1, nums2);

        assertEquals(expected, actual);
    }
}
