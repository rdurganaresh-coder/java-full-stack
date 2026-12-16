package leetcode.heaps.lc_2333_minimum_sum_of_squared_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2333_MinimumSumOfSquaredDifference_Approach1}.
 * Problem: Minimum Sum of Squared Difference - https://leetcode.com/problems/minimum-sum-of-squared-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2333_MinimumSumOfSquaredDifference_Approach1Test {

    private final Solution2333_MinimumSumOfSquaredDifference_Approach1 solution = new Solution2333_MinimumSumOfSquaredDifference_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,2,3,4], nums2 = [2,10,20,19], k1 = 0, k2 = 0
        // Output: 579
        int[] nums1 = new int[]{1, 2, 3, 4};
        int[] nums2 = new int[]{2, 10, 20, 19};
        int k1 = 0;
        int k2 = 0;
        long expected = 579L;

        long actual = solution.minSumSquareDiff(nums1, nums2, k1, k2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,4,10,12], nums2 = [5,8,6,9], k1 = 1, k2 = 1
        // Output: 43
        int[] nums1 = new int[]{1, 4, 10, 12};
        int[] nums2 = new int[]{5, 8, 6, 9};
        int k1 = 1;
        int k2 = 1;
        long expected = 43L;

        long actual = solution.minSumSquareDiff(nums1, nums2, k1, k2);

        assertEquals(expected, actual);
    }
}
