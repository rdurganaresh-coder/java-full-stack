package leetcode.dp.lc_0022_generate_parentheses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0022_GenerateParentheses_Approach1}.
 * Problem: Generate Parentheses - https://leetcode.com/problems/generate-parentheses/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0022_GenerateParentheses_Approach1Test {

    private final Solution0022_GenerateParentheses_Approach1 solution = new Solution0022_GenerateParentheses_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: ["((()))","(()())","(())()","()(())","()()()"]
        int n = 3;
        List<String> expected = List.of("((()))", "(()())", "(())()", "()(())", "()()()");

        List<String> actual = solution.generateParenthesis(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: ["()"]
        int n = 1;
        List<String> expected = List.of("()");

        List<String> actual = solution.generateParenthesis(n);

        assertEquals(expected, actual);
    }
}
