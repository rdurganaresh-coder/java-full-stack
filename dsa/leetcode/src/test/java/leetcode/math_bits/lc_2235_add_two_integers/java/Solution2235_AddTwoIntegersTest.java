package leetcode.math_bits.lc_2235_add_two_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2235_AddTwoIntegers}.
 * Problem: Add Two Integers - https://leetcode.com/problems/add-two-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2235_AddTwoIntegersTest {

    private final Solution2235_AddTwoIntegers solution = new Solution2235_AddTwoIntegers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num1 = 12, num2 = 5
        // Output: 17
        int num1 = 12;
        int num2 = 5;
        int expected = 17;

        int actual = solution.sum(num1, num2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num1 = -10, num2 = 4
        // Output: -6
        int num1 = -10;
        int num2 = 4;
        int expected = -6;

        int actual = solution.sum(num1, num2);

        assertEquals(expected, actual);
    }
}
