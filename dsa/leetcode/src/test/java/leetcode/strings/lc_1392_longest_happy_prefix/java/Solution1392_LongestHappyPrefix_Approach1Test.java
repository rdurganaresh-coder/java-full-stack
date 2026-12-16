package leetcode.strings.lc_1392_longest_happy_prefix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1392_LongestHappyPrefix_Approach1}.
 * Problem: Longest Happy Prefix - https://leetcode.com/problems/longest-happy-prefix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1392_LongestHappyPrefix_Approach1Test {

    private final Solution1392_LongestHappyPrefix_Approach1 solution = new Solution1392_LongestHappyPrefix_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "level"
        // Output: "l"
        String s = "level";
        String expected = "l";

        String actual = solution.longestPrefix(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ababab"
        // Output: "abab"
        String s = "ababab";
        String expected = "abab";

        String actual = solution.longestPrefix(s);

        assertEquals(expected, actual);
    }
}
