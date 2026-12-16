package leetcode.two_pointers.lc_0076_minimum_window_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0076_MinimumWindowSubstring}.
 * Problem: Minimum Window Substring - https://leetcode.com/problems/minimum-window-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0076_MinimumWindowSubstringTest {

    private final Solution0076_MinimumWindowSubstring solution = new Solution0076_MinimumWindowSubstring();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ADOBECODEBANC", t = "ABC"
        // Output: "BANC"
        String s = "ADOBECODEBANC";
        String t = "ABC";
        String expected = "BANC";

        String actual = solution.minWindow(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "a", t = "a"
        // Output: "a"
        String s = "a";
        String t = "a";
        String expected = "a";

        String actual = solution.minWindow(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "a", t = "aa"
        // Output: ""
        String s = "a";
        String t = "aa";
        String expected = "";

        String actual = solution.minWindow(s, t);

        assertEquals(expected, actual);
    }
}
