package leetcode.math_bits.lc_0319_bulb_switcher.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0319_BulbSwitcher}.
 * Problem: Bulb Switcher - https://leetcode.com/problems/bulb-switcher/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0319_BulbSwitcherTest {

    private final Solution0319_BulbSwitcher solution = new Solution0319_BulbSwitcher();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: 1
        int n = 3;
        int expected = 1;

        int actual = solution.bulbSwitch(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 0
        // Output: 0
        int n = 0;
        int expected = 0;

        int actual = solution.bulbSwitch(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        int expected = 1;

        int actual = solution.bulbSwitch(n);

        assertEquals(expected, actual);
    }
}
