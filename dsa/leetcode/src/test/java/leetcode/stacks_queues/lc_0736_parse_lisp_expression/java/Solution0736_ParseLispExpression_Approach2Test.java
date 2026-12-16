package leetcode.stacks_queues.lc_0736_parse_lisp_expression.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0736_ParseLispExpression_Approach2}.
 * Problem: Parse Lisp Expression - https://leetcode.com/problems/parse-lisp-expression/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0736_ParseLispExpression_Approach2Test {

    private final Solution0736_ParseLispExpression_Approach2 solution = new Solution0736_ParseLispExpression_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  expression = "(let x 2 (mult x (let x 3 y 4 (add x y))))"
        // Output: 14
        String expression = "(let x 2 (mult x (let x 3 y 4 (add x y))))";
        int expected = 14;

        int actual = solution.evaluate(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  expression = "(let x 3 x 2 x)"
        // Output: 2
        String expression = "(let x 3 x 2 x)";
        int expected = 2;

        int actual = solution.evaluate(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  expression = "(let x 1 y 2 x (add x y) (add x y))"
        // Output: 5
        String expression = "(let x 1 y 2 x (add x y) (add x y))";
        int expected = 5;

        int actual = solution.evaluate(expression);

        assertEquals(expected, actual);
    }
}
