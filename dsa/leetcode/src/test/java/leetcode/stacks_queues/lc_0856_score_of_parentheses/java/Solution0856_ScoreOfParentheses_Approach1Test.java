package leetcode.stacks_queues.lc_0856_score_of_parentheses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0856_ScoreOfParentheses_Approach1}.
 * Problem: Score of Parentheses - https://leetcode.com/problems/score-of-parentheses/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0856_ScoreOfParentheses_Approach1Test {

    private final Solution0856_ScoreOfParentheses_Approach1 solution = new Solution0856_ScoreOfParentheses_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "()"
        // Output: 1
        String S = "()";
        int expected = 1;

        int actual = solution.scoreOfParentheses(S);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "(())"
        // Output: 2
        String S = "(())";
        int expected = 2;

        int actual = solution.scoreOfParentheses(S);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "()()"
        // Output: 2
        String S = "()()";
        int expected = 2;

        int actual = solution.scoreOfParentheses(S);

        assertEquals(expected, actual);
    }
}
