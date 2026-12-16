package leetcode.two_pointers.lc_2958_length_of_longest_subarray_with_at_most_k_frequency.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1}.
 * Problem: Length of Longest Subarray With at Most K Frequency - https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1Test {

    private final Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1 solution = new Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,1,2,3,1,2], k = 2
        // Output: 6
        int[] nums = new int[]{1, 2, 3, 1, 2, 3, 1, 2};
        int k = 2;
        int expected = 6;

        int actual = solution.maxSubarrayLength(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,1,2,1,2,1,2], k = 1
        // Output: 2
        int[] nums = new int[]{1, 2, 1, 2, 1, 2, 1, 2};
        int k = 1;
        int expected = 2;

        int actual = solution.maxSubarrayLength(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,5,5,5,5,5,5], k = 4
        // Output: 4
        int[] nums = new int[]{5, 5, 5, 5, 5, 5, 5};
        int k = 4;
        int expected = 4;

        int actual = solution.maxSubarrayLength(nums, k);

        assertEquals(expected, actual);
    }
}
