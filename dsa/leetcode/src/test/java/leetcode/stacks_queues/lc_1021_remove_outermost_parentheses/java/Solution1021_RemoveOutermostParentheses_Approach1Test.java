package leetcode.stacks_queues.lc_1021_remove_outermost_parentheses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1021_RemoveOutermostParentheses_Approach1}.
 * Problem: Remove Outermost Parentheses - https://leetcode.com/problems/remove-outermost-parentheses/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1021_RemoveOutermostParentheses_Approach1Test {

    private final Solution1021_RemoveOutermostParentheses_Approach1 solution = new Solution1021_RemoveOutermostParentheses_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "(()())(())"
        // Output: "()()()"
        String s = "(()())(())";
        String expected = "()()()";

        String actual = solution.removeOuterParentheses(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "(()())(())(()(()))"
        // Output: "()()()()(())"
        String s = "(()())(())(()(()))";
        String expected = "()()()()(())";

        String actual = solution.removeOuterParentheses(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "()()"
        // Output: ""
        String s = "()()";
        String expected = "";

        String actual = solution.removeOuterParentheses(s);

        assertEquals(expected, actual);
    }
}
