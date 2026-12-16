package leetcode.dp.lc_1896_minimum_cost_to_change_the_final_value_of_expression.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1896_MinimumCostToChangeTheFinalValueOfExpression}.
 * Problem: Minimum Cost to Change the Final Value of Expression - https://leetcode.com/problems/minimum-cost-to-change-the-final-value-of-expression/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1896_MinimumCostToChangeTheFinalValueOfExpressionTest {

    private final Solution1896_MinimumCostToChangeTheFinalValueOfExpression solution = new Solution1896_MinimumCostToChangeTheFinalValueOfExpression();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  expression = "1&(0|1)"
        // Output: 1
        String expression = "1&(0|1)";
        int expected = 1;

        int actual = solution.minOperationsToFlip(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  expression = "(0&0)&(0&0&0)"
        // Output: 3
        String expression = "(0&0)&(0&0&0)";
        int expected = 3;

        int actual = solution.minOperationsToFlip(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  expression = "(0|(1|0&1))"
        // Output: 1
        String expression = "(0|(1|0&1))";
        int expected = 1;

        int actual = solution.minOperationsToFlip(expression);

        assertEquals(expected, actual);
    }
}
