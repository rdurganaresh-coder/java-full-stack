package leetcode.dp.lc_3472_longest_palindromic_subsequence_after_at_most_k_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1}.
 * Problem: Longest Palindromic Subsequence After at Most K Operations - https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1Test {

    private final Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1 solution = new Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abced", k = 2
        // Output: 3
        String s = "abced";
        int k = 2;
        int expected = 3;

        int actual = solution.longestPalindromicSubsequence(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaazzz", k = 4
        // Output: 6
        String s = "aaazzz";
        int k = 4;
        int expected = 6;

        int actual = solution.longestPalindromicSubsequence(s, k);

        assertEquals(expected, actual);
    }
}
