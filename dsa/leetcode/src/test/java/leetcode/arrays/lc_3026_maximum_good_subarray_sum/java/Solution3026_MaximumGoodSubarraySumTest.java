package leetcode.arrays.lc_3026_maximum_good_subarray_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3026_MaximumGoodSubarraySum}.
 * Problem: Maximum Good Subarray Sum - https://leetcode.com/problems/maximum-good-subarray-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3026_MaximumGoodSubarraySumTest {

    private final Solution3026_MaximumGoodSubarraySum solution = new Solution3026_MaximumGoodSubarraySum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5,6], k = 1
        // Output: 11
        int[] nums = new int[]{1, 2, 3, 4, 5, 6};
        int k = 1;
        long expected = 11L;

        long actual = solution.maximumSubarraySum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,3,2,4,5], k = 3
        // Output: 11
        int[] nums = new int[]{-1, 3, 2, 4, 5};
        int k = 3;
        long expected = 11L;

        long actual = solution.maximumSubarraySum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-1,-2,-3,-4], k = 2
        // Output: -6
        int[] nums = new int[]{-1, -2, -3, -4};
        int k = 2;
        long expected = -6L;

        long actual = solution.maximumSubarraySum(nums, k);

        assertEquals(expected, actual);
    }
}
