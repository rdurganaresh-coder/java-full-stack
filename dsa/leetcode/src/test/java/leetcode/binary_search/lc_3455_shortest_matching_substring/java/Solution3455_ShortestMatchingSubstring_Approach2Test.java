package leetcode.binary_search.lc_3455_shortest_matching_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3455_ShortestMatchingSubstring_Approach2}.
 * Problem: Shortest Matching Substring - https://leetcode.com/problems/shortest-matching-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3455_ShortestMatchingSubstring_Approach2Test {

    private final Solution3455_ShortestMatchingSubstring_Approach2 solution = new Solution3455_ShortestMatchingSubstring_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abaacbaecebce", p = "ba*c*ce"
        // Output: 8
        String s = "abaacbaecebce";
        String p = "ba*c*ce";
        int expected = 8;

        int actual = solution.shortestMatchingSubstring(s, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "baccbaadbc", p = "cc*baa*adb"
        // Output: -1
        String s = "baccbaadbc";
        String p = "cc*baa*adb";
        int expected = -1;

        int actual = solution.shortestMatchingSubstring(s, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "a", p = "**"
        // Output: 0
        String s = "a";
        String p = "**";
        int expected = 0;

        int actual = solution.shortestMatchingSubstring(s, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  s = "madlogic", p = "*adlogi*"
        // Output: 6
        String s = "madlogic";
        String p = "*adlogi*";
        int expected = 6;

        int actual = solution.shortestMatchingSubstring(s, p);

        assertEquals(expected, actual);
    }
}
