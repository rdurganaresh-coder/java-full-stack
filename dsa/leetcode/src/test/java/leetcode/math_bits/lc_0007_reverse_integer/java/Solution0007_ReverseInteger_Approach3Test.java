package leetcode.math_bits.lc_0007_reverse_integer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0007_ReverseInteger_Approach3}.
 * Problem: Reverse Integer - https://leetcode.com/problems/reverse-integer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0007_ReverseInteger_Approach3Test {

    private final Solution0007_ReverseInteger_Approach3 solution = new Solution0007_ReverseInteger_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 123
        // Output: 321
        int x = 123;
        int expected = 321;

        int actual = solution.reverse(x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = -123
        // Output: -321
        int x = -123;
        int expected = -321;

        int actual = solution.reverse(x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  x = 120
        // Output: 21
        int x = 120;
        int expected = 21;

        int actual = solution.reverse(x);

        assertEquals(expected, actual);
    }
}
