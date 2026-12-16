package leetcode.math_bits.lc_0738_monotone_increasing_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0738_MonotoneIncreasingDigits}.
 * Problem: Monotone Increasing Digits - https://leetcode.com/problems/monotone-increasing-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0738_MonotoneIncreasingDigitsTest {

    private final Solution0738_MonotoneIncreasingDigits solution = new Solution0738_MonotoneIncreasingDigits();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10
        // Output: 9
        int n = 10;
        int expected = 9;

        int actual = solution.monotoneIncreasingDigits(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1234
        // Output: 1234
        int n = 1234;
        int expected = 1234;

        int actual = solution.monotoneIncreasingDigits(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 332
        // Output: 299
        int n = 332;
        int expected = 299;

        int actual = solution.monotoneIncreasingDigits(n);

        assertEquals(expected, actual);
    }
}
