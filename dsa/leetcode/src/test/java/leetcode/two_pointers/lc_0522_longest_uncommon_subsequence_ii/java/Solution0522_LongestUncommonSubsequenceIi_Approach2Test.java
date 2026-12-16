package leetcode.two_pointers.lc_0522_longest_uncommon_subsequence_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0522_LongestUncommonSubsequenceIi_Approach2}.
 * Problem: Longest Uncommon Subsequence II - https://leetcode.com/problems/longest-uncommon-subsequence-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0522_LongestUncommonSubsequenceIi_Approach2Test {

    private final Solution0522_LongestUncommonSubsequenceIi_Approach2 solution = new Solution0522_LongestUncommonSubsequenceIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  strs = ["aba","cdc","eae"]
        // Output: 3
        String[] strs = new String[]{"aba", "cdc", "eae"};
        int expected = 3;

        int actual = solution.findLUSlength(strs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  strs = ["aaa","aaa","aa"]
        // Output: -1
        String[] strs = new String[]{"aaa", "aaa", "aa"};
        int expected = -1;

        int actual = solution.findLUSlength(strs);

        assertEquals(expected, actual);
    }
}
