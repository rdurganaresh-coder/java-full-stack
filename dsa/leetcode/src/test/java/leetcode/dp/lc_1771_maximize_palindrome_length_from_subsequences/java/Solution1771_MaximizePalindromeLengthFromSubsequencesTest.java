package leetcode.dp.lc_1771_maximize_palindrome_length_from_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1771_MaximizePalindromeLengthFromSubsequences}.
 * Problem: Maximize Palindrome Length From Subsequences - https://leetcode.com/problems/maximize-palindrome-length-from-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1771_MaximizePalindromeLengthFromSubsequencesTest {

    private final Solution1771_MaximizePalindromeLengthFromSubsequences solution = new Solution1771_MaximizePalindromeLengthFromSubsequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "cacb", word2 = "cbba"
        // Output: 5
        String word1 = "cacb";
        String word2 = "cbba";
        int expected = 5;

        int actual = solution.longestPalindrome(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "ab", word2 = "ab"
        // Output: 3
        String word1 = "ab";
        String word2 = "ab";
        int expected = 3;

        int actual = solution.longestPalindrome(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word1 = "aa", word2 = "bb"
        // Output: 0
        String word1 = "aa";
        String word2 = "bb";
        int expected = 0;

        int actual = solution.longestPalindrome(word1, word2);

        assertEquals(expected, actual);
    }
}
