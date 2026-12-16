package leetcode.dp.lc_0730_count_different_palindromic_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0730_CountDifferentPalindromicSubsequences_Approach1}.
 * Problem: Count Different Palindromic Subsequences - https://leetcode.com/problems/count-different-palindromic-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0730_CountDifferentPalindromicSubsequences_Approach1Test {

    private final Solution0730_CountDifferentPalindromicSubsequences_Approach1 solution = new Solution0730_CountDifferentPalindromicSubsequences_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "bccb"
        // Output: 6
        String s = "bccb";
        int expected = 6;

        int actual = solution.countPalindromicSubsequences(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcdabcdabcdabcdabcdabcdabcdabcddcbadcbadcbadcbadcbadcbadcbadcba"
        // Output: 104860361
        String s = "abcdabcdabcdabcdabcdabcdabcdabcddcbadcbadcbadcbadcbadcbadcbadcba";
        int expected = 104860361;

        int actual = solution.countPalindromicSubsequences(s);

        assertEquals(expected, actual);
    }
}
