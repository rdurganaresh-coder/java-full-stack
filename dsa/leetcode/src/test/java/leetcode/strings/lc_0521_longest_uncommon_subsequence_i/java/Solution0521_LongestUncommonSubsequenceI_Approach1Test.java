package leetcode.strings.lc_0521_longest_uncommon_subsequence_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0521_LongestUncommonSubsequenceI_Approach1}.
 * Problem: Longest Uncommon Subsequence I - https://leetcode.com/problems/longest-uncommon-subsequence-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0521_LongestUncommonSubsequenceI_Approach1Test {

    private final Solution0521_LongestUncommonSubsequenceI_Approach1 solution = new Solution0521_LongestUncommonSubsequenceI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = "aba", b = "cdc"
        // Output: 3
        String a = "aba";
        String b = "cdc";
        int expected = 3;

        int actual = solution.findLUSlength(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = "aaa", b = "bbb"
        // Output: 3
        String a = "aaa";
        String b = "bbb";
        int expected = 3;

        int actual = solution.findLUSlength(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  a = "aaa", b = "aaa"
        // Output: -1
        String a = "aaa";
        String b = "aaa";
        int expected = -1;

        int actual = solution.findLUSlength(a, b);

        assertEquals(expected, actual);
    }
}
