package leetcode.math_bits.lc_0523_continuous_subarray_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0523_ContinuousSubarraySum_Approach2}.
 * Problem: Continuous Subarray Sum - https://leetcode.com/problems/continuous-subarray-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0523_ContinuousSubarraySum_Approach2Test {

    private final Solution0523_ContinuousSubarraySum_Approach2 solution = new Solution0523_ContinuousSubarraySum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [23,2,4,6,7], k = 6
        // Output: true
        int[] nums = new int[]{23, 2, 4, 6, 7};
        int k = 6;
        boolean expected = true;

        boolean actual = solution.checkSubarraySum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [23,2,6,4,7], k = 6
        // Output: true
        int[] nums = new int[]{23, 2, 6, 4, 7};
        int k = 6;
        boolean expected = true;

        boolean actual = solution.checkSubarraySum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [23,2,6,4,7], k = 13
        // Output: false
        int[] nums = new int[]{23, 2, 6, 4, 7};
        int k = 13;
        boolean expected = false;

        boolean actual = solution.checkSubarraySum(nums, k);

        assertEquals(expected, actual);
    }
}
