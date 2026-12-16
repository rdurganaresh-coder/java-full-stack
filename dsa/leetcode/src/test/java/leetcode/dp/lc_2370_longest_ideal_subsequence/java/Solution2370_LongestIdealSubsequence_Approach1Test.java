package leetcode.dp.lc_2370_longest_ideal_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2370_LongestIdealSubsequence_Approach1}.
 * Problem: Longest Ideal Subsequence - https://leetcode.com/problems/longest-ideal-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2370_LongestIdealSubsequence_Approach1Test {

    private final Solution2370_LongestIdealSubsequence_Approach1 solution = new Solution2370_LongestIdealSubsequence_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "acfgbd", k = 2
        // Output: 4
        String s = "acfgbd";
        int k = 2;
        int expected = 4;

        int actual = solution.longestIdealString(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcd", k = 3
        // Output: 4
        String s = "abcd";
        int k = 3;
        int expected = 4;

        int actual = solution.longestIdealString(s, k);

        assertEquals(expected, actual);
    }
}
