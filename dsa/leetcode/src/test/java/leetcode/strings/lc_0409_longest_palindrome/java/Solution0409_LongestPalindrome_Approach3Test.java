package leetcode.strings.lc_0409_longest_palindrome.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0409_LongestPalindrome_Approach3}.
 * Problem: Longest Palindrome - https://leetcode.com/problems/longest-palindrome/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0409_LongestPalindrome_Approach3Test {

    private final Solution0409_LongestPalindrome_Approach3 solution = new Solution0409_LongestPalindrome_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abccccdd"
        // Output: 7
        String s = "abccccdd";
        int expected = 7;

        int actual = solution.longestPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "a"
        // Output: 1
        String s = "a";
        int expected = 1;

        int actual = solution.longestPalindrome(s);

        assertEquals(expected, actual);
    }
}
