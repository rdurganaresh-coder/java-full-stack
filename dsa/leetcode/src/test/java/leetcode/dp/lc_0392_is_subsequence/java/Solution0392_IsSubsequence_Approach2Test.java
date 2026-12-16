package leetcode.dp.lc_0392_is_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0392_IsSubsequence_Approach2}.
 * Problem: Is Subsequence - https://leetcode.com/problems/is-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0392_IsSubsequence_Approach2Test {

    private final Solution0392_IsSubsequence_Approach2 solution = new Solution0392_IsSubsequence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc", t = "ahbgdc"
        // Output: true
        String s = "abc";
        String t = "ahbgdc";
        boolean expected = true;

        boolean actual = solution.isSubsequence(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "axc", t = "ahbgdc"
        // Output: false
        String s = "axc";
        String t = "ahbgdc";
        boolean expected = false;

        boolean actual = solution.isSubsequence(s, t);

        assertEquals(expected, actual);
    }
}
