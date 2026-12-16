package leetcode.math_bits.lc_0991_broken_calculator.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0991_BrokenCalculator_Approach2}.
 * Problem: Broken Calculator - https://leetcode.com/problems/broken-calculator/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0991_BrokenCalculator_Approach2Test {

    private final Solution0991_BrokenCalculator_Approach2 solution = new Solution0991_BrokenCalculator_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  startValue = 2, target = 3
        // Output: 2
        int startValue = 2;
        int target = 3;
        int expected = 2;

        int actual = solution.brokenCalc(startValue, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  startValue = 5, target = 8
        // Output: 2
        int startValue = 5;
        int target = 8;
        int expected = 2;

        int actual = solution.brokenCalc(startValue, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  startValue = 3, target = 10
        // Output: 3
        int startValue = 3;
        int target = 10;
        int expected = 3;

        int actual = solution.brokenCalc(startValue, target);

        assertEquals(expected, actual);
    }
}
