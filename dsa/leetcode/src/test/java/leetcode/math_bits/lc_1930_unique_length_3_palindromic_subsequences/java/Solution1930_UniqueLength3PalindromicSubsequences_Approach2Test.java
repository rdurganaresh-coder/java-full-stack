package leetcode.math_bits.lc_1930_unique_length_3_palindromic_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1930_UniqueLength3PalindromicSubsequences_Approach2}.
 * Problem: Unique Length-3 Palindromic Subsequences - https://leetcode.com/problems/unique-length-3-palindromic-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1930_UniqueLength3PalindromicSubsequences_Approach2Test {

    private final Solution1930_UniqueLength3PalindromicSubsequences_Approach2 solution = new Solution1930_UniqueLength3PalindromicSubsequences_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aabca"
        // Output: 3
        String s = "aabca";
        int expected = 3;

        int actual = solution.countPalindromicSubsequence(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "adc"
        // Output: 0
        String s = "adc";
        int expected = 0;

        int actual = solution.countPalindromicSubsequence(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "bbcbaba"
        // Output: 4
        String s = "bbcbaba";
        int expected = 4;

        int actual = solution.countPalindromicSubsequence(s);

        assertEquals(expected, actual);
    }
}
