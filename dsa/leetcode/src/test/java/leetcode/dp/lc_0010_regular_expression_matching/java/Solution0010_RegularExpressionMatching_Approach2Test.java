package leetcode.dp.lc_0010_regular_expression_matching.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0010_RegularExpressionMatching_Approach2}.
 * Problem: Regular Expression Matching - https://leetcode.com/problems/regular-expression-matching/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0010_RegularExpressionMatching_Approach2Test {

    private final Solution0010_RegularExpressionMatching_Approach2 solution = new Solution0010_RegularExpressionMatching_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aa", p = "a"
        // Output: false
        String text = "aa";
        String pattern = "a";
        boolean expected = false;

        boolean actual = solution.isMatch(text, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aa", p = "a*"
        // Output: true
        String text = "aa";
        String pattern = "a*";
        boolean expected = true;

        boolean actual = solution.isMatch(text, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "ab", p = ".*"
        // Output: true
        String text = "ab";
        String pattern = ".*";
        boolean expected = true;

        boolean actual = solution.isMatch(text, pattern);

        assertEquals(expected, actual);
    }
}
