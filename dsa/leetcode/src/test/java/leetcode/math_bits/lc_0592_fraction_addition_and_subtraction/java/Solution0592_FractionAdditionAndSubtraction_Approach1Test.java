package leetcode.math_bits.lc_0592_fraction_addition_and_subtraction.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0592_FractionAdditionAndSubtraction_Approach1}.
 * Problem: Fraction Addition and Subtraction - https://leetcode.com/problems/fraction-addition-and-subtraction/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0592_FractionAdditionAndSubtraction_Approach1Test {

    private final Solution0592_FractionAdditionAndSubtraction_Approach1 solution = new Solution0592_FractionAdditionAndSubtraction_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  expression = "-1/2+1/2"
        // Output: "0/1"
        String expression = "-1/2+1/2";
        String expected = "0/1";

        String actual = solution.fractionAddition(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  expression = "-1/2+1/2+1/3"
        // Output: "1/3"
        String expression = "-1/2+1/2+1/3";
        String expected = "1/3";

        String actual = solution.fractionAddition(expression);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  expression = "1/3-1/2"
        // Output: "-1/6"
        String expression = "1/3-1/2";
        String expected = "-1/6";

        String actual = solution.fractionAddition(expression);

        assertEquals(expected, actual);
    }
}
