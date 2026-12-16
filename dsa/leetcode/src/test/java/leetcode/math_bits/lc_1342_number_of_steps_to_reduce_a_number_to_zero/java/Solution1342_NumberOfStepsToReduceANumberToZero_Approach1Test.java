package leetcode.math_bits.lc_1342_number_of_steps_to_reduce_a_number_to_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1342_NumberOfStepsToReduceANumberToZero_Approach1}.
 * Problem: Number of Steps to Reduce a Number to Zero - https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1342_NumberOfStepsToReduceANumberToZero_Approach1Test {

    private final Solution1342_NumberOfStepsToReduceANumberToZero_Approach1 solution = new Solution1342_NumberOfStepsToReduceANumberToZero_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 14
        // Output: 6
        int num = 14;
        int expected = 6;

        int actual = solution.numberOfSteps(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 8
        // Output: 4
        int num = 8;
        int expected = 4;

        int actual = solution.numberOfSteps(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = 123
        // Output: 12
        int num = 123;
        int expected = 12;

        int actual = solution.numberOfSteps(num);

        assertEquals(expected, actual);
    }
}
