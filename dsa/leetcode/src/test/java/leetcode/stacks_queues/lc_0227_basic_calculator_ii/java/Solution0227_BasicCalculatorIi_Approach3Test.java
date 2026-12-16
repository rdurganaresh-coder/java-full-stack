package leetcode.stacks_queues.lc_0227_basic_calculator_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0227_BasicCalculatorIi_Approach3}.
 * Problem: Basic Calculator II - https://leetcode.com/problems/basic-calculator-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0227_BasicCalculatorIi_Approach3Test {

    private final Solution0227_BasicCalculatorIi_Approach3 solution = new Solution0227_BasicCalculatorIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "3+2*2"
        // Output: 7
        String s = "3+2*2";
        int expected = 7;

        int actual = solution.calculate(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = " 3/2 "
        // Output: 1
        String s = " 3/2 ";
        int expected = 1;

        int actual = solution.calculate(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = " 3+5 / 2 "
        // Output: 5
        String s = " 3+5 / 2 ";
        int expected = 5;

        int actual = solution.calculate(s);

        assertEquals(expected, actual);
    }
}
