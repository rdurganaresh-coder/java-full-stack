package leetcode.dp.lc_2484_count_palindromic_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2484_CountPalindromicSubsequences_Approach1}.
 * Problem: Count Palindromic Subsequences - https://leetcode.com/problems/count-palindromic-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2484_CountPalindromicSubsequences_Approach1Test {

    private final Solution2484_CountPalindromicSubsequences_Approach1 solution = new Solution2484_CountPalindromicSubsequences_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "103301"
        // Output: 2
        String s = "103301";
        int expected = 2;

        int actual = solution.countPalindromes(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0000000"
        // Output: 21
        String s = "0000000";
        int expected = 21;

        int actual = solution.countPalindromes(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "9999900000"
        // Output: 2
        String s = "9999900000";
        int expected = 2;

        int actual = solution.countPalindromes(s);

        assertEquals(expected, actual);
    }
}
