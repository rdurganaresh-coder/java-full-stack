package leetcode.arrays.lc_0560_subarray_sum_equals_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0560_SubarraySumEqualsK_Approach3}.
 * Problem: Subarray Sum Equals K - https://leetcode.com/problems/subarray-sum-equals-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0560_SubarraySumEqualsK_Approach3Test {

    private final Solution0560_SubarraySumEqualsK_Approach3 solution = new Solution0560_SubarraySumEqualsK_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,1], k = 2
        // Output: 2
        int[] nums = new int[]{1, 1, 1};
        int k = 2;
        int expected = 2;

        int actual = solution.subarraySum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3], k = 3
        // Output: 2
        int[] nums = new int[]{1, 2, 3};
        int k = 3;
        int expected = 2;

        int actual = solution.subarraySum(nums, k);

        assertEquals(expected, actual);
    }
}
