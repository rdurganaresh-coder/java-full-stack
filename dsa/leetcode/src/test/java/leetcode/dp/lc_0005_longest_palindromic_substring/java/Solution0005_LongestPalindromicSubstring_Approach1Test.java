package leetcode.dp.lc_0005_longest_palindromic_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0005_LongestPalindromicSubstring_Approach1}.
 * Problem: Longest Palindromic Substring - https://leetcode.com/problems/longest-palindromic-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0005_LongestPalindromicSubstring_Approach1Test {

    private final Solution0005_LongestPalindromicSubstring_Approach1 solution = new Solution0005_LongestPalindromicSubstring_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "babad"
        // Output: "bab"
        String s = "babad";
        String expected = "bab";

        String actual = solution.longestPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cbbd"
        // Output: "bb"
        String s = "cbbd";
        String expected = "bb";

        String actual = solution.longestPalindrome(s);

        assertEquals(expected, actual);
    }
}
