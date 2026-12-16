package leetcode.math_bits.lc_1414_find_the_minimum_number_of_fibonacci_numbers_whose_sum_is_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2}.
 * Problem: Find the Minimum Number of Fibonacci Numbers Whose Sum Is K - https://leetcode.com/problems/find-the-minimum-number-of-fibonacci-numbers-whose-sum-is-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2Test {

    private final Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2 solution = new Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 7
        // Output: 2
        int k = 7;
        int expected = 2;

        int actual = solution.findMinFibonacciNumbers(k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 10
        // Output: 2
        int k = 10;
        int expected = 2;

        int actual = solution.findMinFibonacciNumbers(k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  k = 19
        // Output: 3
        int k = 19;
        int expected = 3;

        int actual = solution.findMinFibonacciNumbers(k);

        assertEquals(expected, actual);
    }
}
