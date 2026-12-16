package leetcode.dp.lc_0516_longest_palindromic_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0516_LongestPalindromicSubsequence_Approach2}.
 * Problem: Longest Palindromic Subsequence - https://leetcode.com/problems/longest-palindromic-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0516_LongestPalindromicSubsequence_Approach2Test {

    private final Solution0516_LongestPalindromicSubsequence_Approach2 solution = new Solution0516_LongestPalindromicSubsequence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "bbbab"
        // Output: 4
        String s = "bbbab";
        int expected = 4;

        int actual = solution.longestPalindromeSubseq(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cbbd"
        // Output: 2
        String s = "cbbd";
        int expected = 2;

        int actual = solution.longestPalindromeSubseq(s);

        assertEquals(expected, actual);
    }
}
