package leetcode.dp.lc_3504_longest_palindrome_after_substring_concatenation_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1}.
 * Problem: Longest Palindrome After Substring Concatenation II - https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1Test {

    private final Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1 solution = new Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "a", t = "a"
        // Output: 2
        String s = "a";
        String t = "a";
        int expected = 2;

        int actual = solution.longestPalindrome(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abc", t = "def"
        // Output: 1
        String s = "abc";
        String t = "def";
        int expected = 1;

        int actual = solution.longestPalindrome(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "b", t = "aaaa"
        // Output: 4
        String s = "b";
        String t = "aaaa";
        int expected = 4;

        int actual = solution.longestPalindrome(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  s = "abcde", t = "ecdba"
        // Output: 5
        String s = "abcde";
        String t = "ecdba";
        int expected = 5;

        int actual = solution.longestPalindrome(s, t);

        assertEquals(expected, actual);
    }
}
