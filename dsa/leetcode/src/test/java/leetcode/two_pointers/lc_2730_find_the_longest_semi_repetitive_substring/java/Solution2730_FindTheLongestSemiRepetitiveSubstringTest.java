package leetcode.two_pointers.lc_2730_find_the_longest_semi_repetitive_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2730_FindTheLongestSemiRepetitiveSubstring}.
 * Problem: Find the Longest Semi-Repetitive Substring - https://leetcode.com/problems/find-the-longest-semi-repetitive-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2730_FindTheLongestSemiRepetitiveSubstringTest {

    private final Solution2730_FindTheLongestSemiRepetitiveSubstring solution = new Solution2730_FindTheLongestSemiRepetitiveSubstring();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "52233"
        // Output: 4
        String s = "52233";
        int expected = 4;

        int actual = solution.longestSemiRepetitiveSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "5494"
        // Output: 4
        String s = "5494";
        int expected = 4;

        int actual = solution.longestSemiRepetitiveSubstring(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1111111"
        // Output: 2
        String s = "1111111";
        int expected = 2;

        int actual = solution.longestSemiRepetitiveSubstring(s);

        assertEquals(expected, actual);
    }
}
