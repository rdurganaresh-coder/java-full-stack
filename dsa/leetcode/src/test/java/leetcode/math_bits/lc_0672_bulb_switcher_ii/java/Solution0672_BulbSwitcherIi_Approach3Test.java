package leetcode.math_bits.lc_0672_bulb_switcher_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0672_BulbSwitcherIi_Approach3}.
 * Problem: Bulb Switcher II - https://leetcode.com/problems/bulb-switcher-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0672_BulbSwitcherIi_Approach3Test {

    private final Solution0672_BulbSwitcherIi_Approach3 solution = new Solution0672_BulbSwitcherIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1, presses = 1
        // Output: 2
        int n = 1;
        int k = 1;
        int expected = 2;

        int actual = solution.flipLights(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, presses = 1
        // Output: 3
        int n = 2;
        int k = 1;
        int expected = 3;

        int actual = solution.flipLights(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, presses = 1
        // Output: 4
        int n = 3;
        int k = 1;
        int expected = 4;

        int actual = solution.flipLights(n, k);

        assertEquals(expected, actual);
    }
}
