package leetcode.math_bits.lc_1542_find_longest_awesome_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1542_FindLongestAwesomeSubstring_Approach2}.
 * Problem: Find Longest Awesome Substring - https://leetcode.com/problems/find-longest-awesome-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1542_FindLongestAwesomeSubstring_Approach2Test {

    private final Solution1542_FindLongestAwesomeSubstring_Approach2 solution = new Solution1542_FindLongestAwesomeSubstring_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "3242415"
        // Output: 5
        String s = "3242415";
        int expected = 5;

        int actual = solution.longestAwesome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "12345678"
        // Output: 1
        String s = "12345678";
        int expected = 1;

        int actual = solution.longestAwesome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "213123"
        // Output: 6
        String s = "213123";
        int expected = 6;

        int actual = solution.longestAwesome(s);

        assertEquals(expected, actual);
    }
}
