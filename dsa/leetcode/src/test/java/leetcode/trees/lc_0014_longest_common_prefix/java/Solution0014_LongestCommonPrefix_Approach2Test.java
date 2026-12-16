package leetcode.trees.lc_0014_longest_common_prefix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0014_LongestCommonPrefix_Approach2}.
 * Problem: Longest Common Prefix - https://leetcode.com/problems/longest-common-prefix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0014_LongestCommonPrefix_Approach2Test {

    private final Solution0014_LongestCommonPrefix_Approach2 solution = new Solution0014_LongestCommonPrefix_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  strs = ["flower","flow","flight"]
        // Output: "fl"
        String[] strs = new String[]{"flower", "flow", "flight"};
        String expected = "fl";

        String actual = solution.longestCommonPrefix(strs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  strs = ["dog","racecar","car"]
        // Output: ""
        String[] strs = new String[]{"dog", "racecar", "car"};
        String expected = "";

        String actual = solution.longestCommonPrefix(strs);

        assertEquals(expected, actual);
    }
}
