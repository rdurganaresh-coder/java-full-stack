package leetcode.two_pointers.lc_1332_remove_palindromic_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1332_RemovePalindromicSubsequences}.
 * Problem: Remove Palindromic Subsequences - https://leetcode.com/problems/remove-palindromic-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1332_RemovePalindromicSubsequencesTest {

    private final Solution1332_RemovePalindromicSubsequences solution = new Solution1332_RemovePalindromicSubsequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ababa"
        // Output: 1
        String s = "ababa";
        int expected = 1;

        int actual = solution.removePalindromeSub(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abb"
        // Output: 2
        String s = "abb";
        int expected = 2;

        int actual = solution.removePalindromeSub(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "baabb"
        // Output: 2
        String s = "baabb";
        int expected = 2;

        int actual = solution.removePalindromeSub(s);

        assertEquals(expected, actual);
    }
}
