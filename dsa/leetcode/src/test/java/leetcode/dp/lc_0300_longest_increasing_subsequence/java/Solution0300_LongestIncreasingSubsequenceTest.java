package leetcode.dp.lc_0300_longest_increasing_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0300_LongestIncreasingSubsequence}.
 * Problem: Longest Increasing Subsequence - https://leetcode.com/problems/longest-increasing-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0300_LongestIncreasingSubsequenceTest {

    private final Solution0300_LongestIncreasingSubsequence solution = new Solution0300_LongestIncreasingSubsequence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,9,2,5,3,7,101,18]
        // Output: 4
        int[] nums = new int[]{10, 9, 2, 5, 3, 7, 101, 18};
        int expected = 4;

        int actual = solution.lengthOfLIS(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,0,3,2,3]
        // Output: 4
        int[] nums = new int[]{0, 1, 0, 3, 2, 3};
        int expected = 4;

        int actual = solution.lengthOfLIS(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [7,7,7,7,7,7,7]
        // Output: 1
        int[] nums = new int[]{7, 7, 7, 7, 7, 7, 7};
        int expected = 1;

        int actual = solution.lengthOfLIS(nums);

        assertEquals(expected, actual);
    }
}
