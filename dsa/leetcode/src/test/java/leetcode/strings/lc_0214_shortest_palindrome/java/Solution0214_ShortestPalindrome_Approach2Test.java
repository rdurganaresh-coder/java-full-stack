package leetcode.strings.lc_0214_shortest_palindrome.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0214_ShortestPalindrome_Approach2}.
 * Problem: Shortest Palindrome - https://leetcode.com/problems/shortest-palindrome/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0214_ShortestPalindrome_Approach2Test {

    private final Solution0214_ShortestPalindrome_Approach2 solution = new Solution0214_ShortestPalindrome_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aacecaaa"
        // Output: "aaacecaaa"
        String s = "aacecaaa";
        String expected = "aaacecaaa";

        String actual = solution.shortestPalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcd"
        // Output: "dcbabcd"
        String s = "abcd";
        String expected = "dcbabcd";

        String actual = solution.shortestPalindrome(s);

        assertEquals(expected, actual);
    }
}
