package leetcode.math_bits.lc_0050_pow_x_n.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0050_PowXN}.
 * Problem: Pow(x, n) - https://leetcode.com/problems/powx-n/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0050_PowXNTest {

    private final Solution0050_PowXN solution = new Solution0050_PowXN();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 2.00000, n = 10
        // Output: 1024.00000
        double x = 2.0;
        int n = 10;
        double expected = 1024.0;

        double actual = solution.myPow(x, n);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 2.10000, n = 3
        // Output: 9.26100
        double x = 2.1;
        int n = 3;
        double expected = 9.261;

        double actual = solution.myPow(x, n);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  x = 2.00000, n = -2
        // Output: 0.25000
        double x = 2.0;
        int n = -2;
        double expected = 0.25;

        double actual = solution.myPow(x, n);

        assertEquals(expected, actual, 1e-5);
    }
}
