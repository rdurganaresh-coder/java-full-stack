package leetcode.math_bits.lc_0231_power_of_two.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0231_PowerOfTwo_Approach2}.
 * Problem: Power of Two - https://leetcode.com/problems/power-of-two/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0231_PowerOfTwo_Approach2Test {

    private final Solution0231_PowerOfTwo_Approach2 solution = new Solution0231_PowerOfTwo_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: true
        int n = 1;
        boolean expected = true;

        boolean actual = solution.isPowerOfTwo(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 16
        // Output: true
        int n = 16;
        boolean expected = true;

        boolean actual = solution.isPowerOfTwo(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3
        // Output: false
        int n = 3;
        boolean expected = false;

        boolean actual = solution.isPowerOfTwo(n);

        assertEquals(expected, actual);
    }
}
