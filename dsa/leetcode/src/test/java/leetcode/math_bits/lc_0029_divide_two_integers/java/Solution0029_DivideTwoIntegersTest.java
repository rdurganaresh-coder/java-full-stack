package leetcode.math_bits.lc_0029_divide_two_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0029_DivideTwoIntegers}.
 * Problem: Divide Two Integers - https://leetcode.com/problems/divide-two-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0029_DivideTwoIntegersTest {

    private final Solution0029_DivideTwoIntegers solution = new Solution0029_DivideTwoIntegers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  dividend = 10, divisor = 3
        // Output: 3
        int dividend = 10;
        int divisor = 3;
        int expected = 3;

        int actual = solution.divide(dividend, divisor);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  dividend = 7, divisor = -3
        // Output: -2
        int dividend = 7;
        int divisor = -3;
        int expected = -2;

        int actual = solution.divide(dividend, divisor);

        assertEquals(expected, actual);
    }
}
