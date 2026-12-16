package leetcode.binary_search.lc_3455_shortest_matching_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3455_ShortestMatchingSubstring_Approach1}.
 * Problem: Shortest Matching Substring - https://leetcode.com/problems/shortest-matching-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3455_ShortestMatchingSubstring_Approach1Test {

    private final Solution3455_ShortestMatchingSubstring_Approach1 solution = new Solution3455_ShortestMatchingSubstring_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abaacbaecebce", p = "ba*c*ce"
        // Output: 8
        String text = "abaacbaecebce";
        String pattern = "ba*c*ce";
        int expected = 8;

        int actual = solution.shortestMatchingSubstring(text, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "baccbaadbc", p = "cc*baa*adb"
        // Output: -1
        String text = "baccbaadbc";
        String pattern = "cc*baa*adb";
        int expected = -1;

        int actual = solution.shortestMatchingSubstring(text, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "a", p = "**"
        // Output: 0
        String text = "a";
        String pattern = "**";
        int expected = 0;

        int actual = solution.shortestMatchingSubstring(text, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  s = "madlogic", p = "*adlogi*"
        // Output: 6
        String text = "madlogic";
        String pattern = "*adlogi*";
        int expected = 6;

        int actual = solution.shortestMatchingSubstring(text, pattern);

        assertEquals(expected, actual);
    }
}
