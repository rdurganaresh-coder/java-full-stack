package leetcode.dp.lc_0044_wildcard_matching.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0044_WildcardMatching_Approach2}.
 * Problem: Wildcard Matching - https://leetcode.com/problems/wildcard-matching/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0044_WildcardMatching_Approach2Test {

    private final Solution0044_WildcardMatching_Approach2 solution = new Solution0044_WildcardMatching_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aa", p = "a"
        // Output: false
        String s = "aa";
        String p = "a";
        boolean expected = false;

        boolean actual = solution.isMatch(s, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aa", p = "*"
        // Output: true
        String s = "aa";
        String p = "*";
        boolean expected = true;

        boolean actual = solution.isMatch(s, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "cb", p = "?a"
        // Output: false
        String s = "cb";
        String p = "?a";
        boolean expected = false;

        boolean actual = solution.isMatch(s, p);

        assertEquals(expected, actual);
    }
}
