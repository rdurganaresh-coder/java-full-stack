package leetcode.math_bits.lc_0326_power_of_three.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0326_PowerOfThree_Approach1}.
 * Problem: Power of Three - https://leetcode.com/problems/power-of-three/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0326_PowerOfThree_Approach1Test {

    private final Solution0326_PowerOfThree_Approach1 solution = new Solution0326_PowerOfThree_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 27
        // Output: true
        int n = 27;
        boolean expected = true;

        boolean actual = solution.isPowerOfThree(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 0
        // Output: false
        int n = 0;
        boolean expected = false;

        boolean actual = solution.isPowerOfThree(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = -1
        // Output: false
        int n = -1;
        boolean expected = false;

        boolean actual = solution.isPowerOfThree(n);

        assertEquals(expected, actual);
    }
}
