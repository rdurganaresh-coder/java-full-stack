package leetcode.math_bits.lc_0263_ugly_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0263_UglyNumber_Approach2}.
 * Problem: Ugly Number - https://leetcode.com/problems/ugly-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0263_UglyNumber_Approach2Test {

    private final Solution0263_UglyNumber_Approach2 solution = new Solution0263_UglyNumber_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6
        // Output: true
        int n = 6;
        boolean expected = true;

        boolean actual = solution.isUgly(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: true
        int n = 1;
        boolean expected = true;

        boolean actual = solution.isUgly(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 14
        // Output: false
        int n = 14;
        boolean expected = false;

        boolean actual = solution.isUgly(n);

        assertEquals(expected, actual);
    }
}
