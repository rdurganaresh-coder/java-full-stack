package leetcode.dp.lc_1143_longest_common_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1143_LongestCommonSubsequence}.
 * Problem: Longest Common Subsequence - https://leetcode.com/problems/longest-common-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1143_LongestCommonSubsequenceTest {

    private final Solution1143_LongestCommonSubsequence solution = new Solution1143_LongestCommonSubsequence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text1 = "abcde", text2 = "ace"
        // Output: 3
        String text1 = "abcde";
        String text2 = "ace";
        int expected = 3;

        int actual = solution.longestCommonSubsequence(text1, text2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text1 = "abc", text2 = "abc"
        // Output: 3
        String text1 = "abc";
        String text2 = "abc";
        int expected = 3;

        int actual = solution.longestCommonSubsequence(text1, text2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  text1 = "abc", text2 = "def"
        // Output: 0
        String text1 = "abc";
        String text2 = "def";
        int expected = 0;

        int actual = solution.longestCommonSubsequence(text1, text2);

        assertEquals(expected, actual);
    }
}
