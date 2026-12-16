package leetcode.math_bits.lc_2485_find_the_pivot_integer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2485_FindThePivotInteger_Approach1}.
 * Problem: Find the Pivot Integer - https://leetcode.com/problems/find-the-pivot-integer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2485_FindThePivotInteger_Approach1Test {

    private final Solution2485_FindThePivotInteger_Approach1 solution = new Solution2485_FindThePivotInteger_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 8
        // Output: 6
        int n = 8;
        int expected = 6;

        int actual = solution.pivotInteger(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        int expected = 1;

        int actual = solution.pivotInteger(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4
        // Output: -1
        int n = 4;
        int expected = -1;

        int actual = solution.pivotInteger(n);

        assertEquals(expected, actual);
    }
}
