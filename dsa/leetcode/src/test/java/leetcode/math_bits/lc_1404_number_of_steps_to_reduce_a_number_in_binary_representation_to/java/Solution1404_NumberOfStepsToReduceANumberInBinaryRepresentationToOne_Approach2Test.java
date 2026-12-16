package leetcode.math_bits.lc_1404_number_of_steps_to_reduce_a_number_in_binary_representation_to.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2}.
 * Problem: Number of Steps to Reduce a Number in Binary Representation to One - https://leetcode.com/problems/number-of-steps-to-reduce-a-number-in-binary-representation-to-one/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2Test {

    private final Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2 solution = new Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1101"
        // Output: 6
        String s = "1101";
        int expected = 6;

        int actual = solution.numSteps(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "10"
        // Output: 1
        String s = "10";
        int expected = 1;

        int actual = solution.numSteps(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1"
        // Output: 0
        String s = "1";
        int expected = 0;

        int actual = solution.numSteps(s);

        assertEquals(expected, actual);
    }
}
