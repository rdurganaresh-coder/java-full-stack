package leetcode.stacks_queues.lc_0020_valid_parentheses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0020_ValidParentheses_Approach1}.
 * Problem: Valid Parentheses - https://leetcode.com/problems/valid-parentheses/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0020_ValidParentheses_Approach1Test {

    private final Solution0020_ValidParentheses_Approach1 solution = new Solution0020_ValidParentheses_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "()"
        // Output: true
        String s = "()";
        boolean expected = true;

        boolean actual = solution.isValid(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "()[]{}"
        // Output: true
        String s = "()[]{}";
        boolean expected = true;

        boolean actual = solution.isValid(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "(]"
        // Output: false
        String s = "(]";
        boolean expected = false;

        boolean actual = solution.isValid(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  s = "([])"
        // Output: true
        String s = "([])";
        boolean expected = true;

        boolean actual = solution.isValid(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 5")
    void example5() {
        // Input:  s = "([)]"
        // Output: false
        String s = "([)]";
        boolean expected = false;

        boolean actual = solution.isValid(s);

        assertEquals(expected, actual);
    }
}
