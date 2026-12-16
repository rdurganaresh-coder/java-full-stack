package leetcode.math_bits.lc_2419_longest_subarray_with_maximum_bitwise_and.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2}.
 * Problem: Longest Subarray With Maximum Bitwise AND - https://leetcode.com/problems/longest-subarray-with-maximum-bitwise-and/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2Test {

    private final Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2 solution = new Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,3,2,2]
        // Output: 2
        int[] nums = new int[]{1, 2, 3, 3, 2, 2};
        int expected = 2;

        int actual = solution.longestSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 1
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 1;

        int actual = solution.longestSubarray(nums);

        assertEquals(expected, actual);
    }
}
