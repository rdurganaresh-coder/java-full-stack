package leetcode.stacks_queues.lc_0224_basic_calculator.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0224_BasicCalculator}.
 * Problem: Basic Calculator - https://leetcode.com/problems/basic-calculator/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0224_BasicCalculatorTest {

    private final Solution0224_BasicCalculator solution = new Solution0224_BasicCalculator();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1 + 1"
        // Output: 2
        String s = "1 + 1";
        int expected = 2;

        int actual = solution.calculate(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = " 2-1 + 2 "
        // Output: 3
        String s = " 2-1 + 2 ";
        int expected = 3;

        int actual = solution.calculate(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "(1+(4+5+2)-3)+(6+8)"
        // Output: 23
        String s = "(1+(4+5+2)-3)+(6+8)";
        int expected = 23;

        int actual = solution.calculate(s);

        assertEquals(expected, actual);
    }
}
