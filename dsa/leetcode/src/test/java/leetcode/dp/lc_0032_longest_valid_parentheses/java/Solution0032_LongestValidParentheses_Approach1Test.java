package leetcode.dp.lc_0032_longest_valid_parentheses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0032_LongestValidParentheses_Approach1}.
 * Problem: Longest Valid Parentheses - https://leetcode.com/problems/longest-valid-parentheses/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0032_LongestValidParentheses_Approach1Test {

    private final Solution0032_LongestValidParentheses_Approach1 solution = new Solution0032_LongestValidParentheses_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "(()"
        // Output: 2
        String s = "(()";
        int expected = 2;

        int actual = solution.longestValidParentheses(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = ")()())"
        // Output: 4
        String s = ")()())";
        int expected = 4;

        int actual = solution.longestValidParentheses(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = ""
        // Output: 0
        String s = "";
        int expected = 0;

        int actual = solution.longestValidParentheses(s);

        assertEquals(expected, actual);
    }
}
