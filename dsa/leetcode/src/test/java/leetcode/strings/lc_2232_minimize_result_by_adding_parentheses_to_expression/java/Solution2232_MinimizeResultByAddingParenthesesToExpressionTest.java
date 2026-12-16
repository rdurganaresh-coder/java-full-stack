package leetcode.strings.lc_2232_minimize_result_by_adding_parentheses_to_expression.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2232_MinimizeResultByAddingParenthesesToExpression}.
 * Problem: Minimize Result by Adding Parentheses to Expression - https://leetcode.com/problems/minimize-result-by-adding-parentheses-to-expression/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2232_MinimizeResultByAddingParenthesesToExpressionTest {

    private final Solution2232_MinimizeResultByAddingParenthesesToExpression solution = new Solution2232_MinimizeResultByAddingParenthesesToExpression();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  expression = "247+38"
        // Output: "2(47+38)"
        String expression = "247+38";
        String expected = "2(47+38)";

        String actual = solution.minimizeResult(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  expression = "12+34"
        // Output: "1(2+3)4"
        String expression = "12+34";
        String expected = "1(2+3)4";

        String actual = solution.minimizeResult(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  expression = "999+999"
        // Output: "(999+999)"
        String expression = "999+999";
        String expected = "(999+999)";

        String actual = solution.minimizeResult(expression);

        assertEquals(expected, actual);
    }
}
