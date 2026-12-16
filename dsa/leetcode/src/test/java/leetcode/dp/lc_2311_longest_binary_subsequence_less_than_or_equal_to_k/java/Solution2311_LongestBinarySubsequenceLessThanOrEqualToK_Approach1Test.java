package leetcode.dp.lc_2311_longest_binary_subsequence_less_than_or_equal_to_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1}.
 * Problem: Longest Binary Subsequence Less Than or Equal to K - https://leetcode.com/problems/longest-binary-subsequence-less-than-or-equal-to-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1Test {

    private final Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1 solution = new Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1001010", k = 5
        // Output: 5
        String s = "1001010";
        int k = 5;
        int expected = 5;

        int actual = solution.longestSubsequence(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "00101001", k = 1
        // Output: 6
        String s = "00101001";
        int k = 1;
        int expected = 6;

        int actual = solution.longestSubsequence(s, k);

        assertEquals(expected, actual);
    }
}
