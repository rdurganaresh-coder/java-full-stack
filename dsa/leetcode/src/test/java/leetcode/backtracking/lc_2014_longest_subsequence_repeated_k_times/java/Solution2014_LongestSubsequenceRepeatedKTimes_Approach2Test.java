package leetcode.backtracking.lc_2014_longest_subsequence_repeated_k_times.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2014_LongestSubsequenceRepeatedKTimes_Approach2}.
 * Problem: Longest Subsequence Repeated k Times - https://leetcode.com/problems/longest-subsequence-repeated-k-times/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2014_LongestSubsequenceRepeatedKTimes_Approach2Test {

    private final Solution2014_LongestSubsequenceRepeatedKTimes_Approach2 solution = new Solution2014_LongestSubsequenceRepeatedKTimes_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "letsleetcode", k = 2
        // Output: "let"
        String s = "letsleetcode";
        int k = 2;
        String expected = "let";

        String actual = solution.longestSubsequenceRepeatedK(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "bb", k = 2
        // Output: "b"
        String s = "bb";
        int k = 2;
        String expected = "b";

        String actual = solution.longestSubsequenceRepeatedK(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "ab", k = 2
        // Output: ""
        String s = "ab";
        int k = 2;
        String expected = "";

        String actual = solution.longestSubsequenceRepeatedK(s, k);

        assertEquals(expected, actual);
    }
}
