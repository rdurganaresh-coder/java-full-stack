package leetcode.math_bits.lc_0371_sum_of_two_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0371_SumOfTwoIntegers_Approach2}.
 * Problem: Sum of Two Integers - https://leetcode.com/problems/sum-of-two-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0371_SumOfTwoIntegers_Approach2Test {

    private final Solution0371_SumOfTwoIntegers_Approach2 solution = new Solution0371_SumOfTwoIntegers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = 1, b = 2
        // Output: 3
        int a = 1;
        int b = 2;
        int expected = 3;

        int actual = solution.getSum(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = 2, b = 3
        // Output: 5
        int a = 2;
        int b = 3;
        int expected = 5;

        int actual = solution.getSum(a, b);

        assertEquals(expected, actual);
    }
}
