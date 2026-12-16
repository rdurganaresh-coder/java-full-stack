package leetcode.stacks_queues.lc_1106_parsing_a_boolean_expression.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1106_ParsingABooleanExpression_Approach1}.
 * Problem: Parsing A Boolean Expression - https://leetcode.com/problems/parsing-a-boolean-expression/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1106_ParsingABooleanExpression_Approach1Test {

    private final Solution1106_ParsingABooleanExpression_Approach1 solution = new Solution1106_ParsingABooleanExpression_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  expression = "&(|(f))"
        // Output: false
        String expression = "&(|(f))";
        boolean expected = false;

        boolean actual = solution.parseBoolExpr(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  expression = "|(f,f,f,t)"
        // Output: true
        String expression = "|(f,f,f,t)";
        boolean expected = true;

        boolean actual = solution.parseBoolExpr(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  expression = "!(&(f,t))"
        // Output: true
        String expression = "!(&(f,t))";
        boolean expected = true;

        boolean actual = solution.parseBoolExpr(expression);

        assertEquals(expected, actual);
    }
}
