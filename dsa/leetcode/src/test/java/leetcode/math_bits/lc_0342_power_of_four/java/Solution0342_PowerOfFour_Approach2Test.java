package leetcode.math_bits.lc_0342_power_of_four.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0342_PowerOfFour_Approach2}.
 * Problem: Power of Four - https://leetcode.com/problems/power-of-four/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0342_PowerOfFour_Approach2Test {

    private final Solution0342_PowerOfFour_Approach2 solution = new Solution0342_PowerOfFour_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 16
        // Output: true
        int n = 16;
        boolean expected = true;

        boolean actual = solution.isPowerOfFour(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5
        // Output: false
        int n = 5;
        boolean expected = false;

        boolean actual = solution.isPowerOfFour(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 1
        // Output: true
        int n = 1;
        boolean expected = true;

        boolean actual = solution.isPowerOfFour(n);

        assertEquals(expected, actual);
    }
}
