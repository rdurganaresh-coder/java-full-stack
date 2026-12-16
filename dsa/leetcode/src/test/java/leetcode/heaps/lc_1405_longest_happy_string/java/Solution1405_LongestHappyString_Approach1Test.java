package leetcode.heaps.lc_1405_longest_happy_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1405_LongestHappyString_Approach1}.
 * Problem: Longest Happy String - https://leetcode.com/problems/longest-happy-string/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1405_LongestHappyString_Approach1Test {

    private final Solution1405_LongestHappyString_Approach1 solution = new Solution1405_LongestHappyString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = 1, b = 1, c = 7
        // Output: "ccaccbcc"
        int a = 1;
        int b = 1;
        int c = 7;
        String expected = "ccaccbcc";

        String actual = solution.longestDiverseString(a, b, c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = 7, b = 1, c = 0
        // Output: "aabaa"
        int a = 7;
        int b = 1;
        int c = 0;
        String expected = "aabaa";

        String actual = solution.longestDiverseString(a, b, c);

        assertEquals(expected, actual);
    }
}
