package leetcode.two_pointers.lc_1763_longest_nice_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1763_LongestNiceSubstring}.
 * Problem: Longest Nice Substring - https://leetcode.com/problems/longest-nice-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1763_LongestNiceSubstringTest {

    private final Solution1763_LongestNiceSubstring solution = new Solution1763_LongestNiceSubstring();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "YazaAay"
        // Output: "aAa"
        String s = "YazaAay";
        String expected = "aAa";

        String actual = solution.longestNiceSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "Bb"
        // Output: "Bb"
        String s = "Bb";
        String expected = "Bb";

        String actual = solution.longestNiceSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "c"
        // Output: ""
        String s = "c";
        String expected = "";

        String actual = solution.longestNiceSubstring(s);

        assertEquals(expected, actual);
    }
}
