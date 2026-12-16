package leetcode.backtracking.lc_0282_expression_add_operators.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0282_ExpressionAddOperators_Approach1}.
 * Problem: Expression Add Operators - https://leetcode.com/problems/expression-add-operators/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0282_ExpressionAddOperators_Approach1Test {

    private final Solution0282_ExpressionAddOperators_Approach1 solution = new Solution0282_ExpressionAddOperators_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "123", target = 6
        // Output: ["1*2*3","1+2+3"]
        String num = "123";
        int target = 6;
        List<String> expected = List.of("1*2*3", "1+2+3");

        List<String> actual = solution.addOperators(num, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "232", target = 8
        // Output: ["2*3+2","2+3*2"]
        String num = "232";
        int target = 8;
        List<String> expected = List.of("2*3+2", "2+3*2");

        List<String> actual = solution.addOperators(num, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "3456237490", target = 9191
        // Output: []
        String num = "3456237490";
        int target = 9191;
        List<String> expected = List.of();

        List<String> actual = solution.addOperators(num, target);

        assertEquals(expected, actual);
    }
}
