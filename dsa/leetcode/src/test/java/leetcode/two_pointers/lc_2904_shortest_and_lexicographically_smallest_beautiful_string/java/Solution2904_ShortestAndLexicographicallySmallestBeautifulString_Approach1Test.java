package leetcode.two_pointers.lc_2904_shortest_and_lexicographically_smallest_beautiful_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1}.
 * Problem: Shortest and Lexicographically Smallest Beautiful String - https://leetcode.com/problems/shortest-and-lexicographically-smallest-beautiful-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1Test {

    private final Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1 solution = new Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "100011001", k = 3
        // Output: "11001"
        String s = "100011001";
        int k = 3;
        String expected = "11001";

        String actual = solution.shortestBeautifulSubstring(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "1011", k = 2
        // Output: "11"
        String s = "1011";
        int k = 2;
        String expected = "11";

        String actual = solution.shortestBeautifulSubstring(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "000", k = 1
        // Output: ""
        String s = "000";
        int k = 1;
        String expected = "";

        String actual = solution.shortestBeautifulSubstring(s, k);

        assertEquals(expected, actual);
    }
}
