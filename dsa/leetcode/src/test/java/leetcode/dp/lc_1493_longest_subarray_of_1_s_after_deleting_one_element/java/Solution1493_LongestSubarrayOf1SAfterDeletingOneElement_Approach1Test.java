package leetcode.dp.lc_1493_longest_subarray_of_1_s_after_deleting_one_element.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1}.
 * Problem: Longest Subarray of 1's After Deleting One Element - https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1Test {

    private final Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1 solution = new Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,0,1]
        // Output: 3
        int[] nums = new int[]{1, 1, 0, 1};
        int expected = 3;

        int actual = solution.longestSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,1,1,0,1,1,0,1]
        // Output: 5
        int[] nums = new int[]{0, 1, 1, 1, 0, 1, 1, 0, 1};
        int expected = 5;

        int actual = solution.longestSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1]
        // Output: 2
        int[] nums = new int[]{1, 1, 1};
        int expected = 2;

        int actual = solution.longestSubarray(nums);

        assertEquals(expected, actual);
    }
}
