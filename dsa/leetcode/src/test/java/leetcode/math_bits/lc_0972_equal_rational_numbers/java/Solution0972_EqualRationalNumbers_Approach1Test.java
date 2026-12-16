package leetcode.math_bits.lc_0972_equal_rational_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0972_EqualRationalNumbers_Approach1}.
 * Problem: Equal Rational Numbers - https://leetcode.com/problems/equal-rational-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0972_EqualRationalNumbers_Approach1Test {

    private final Solution0972_EqualRationalNumbers_Approach1 solution = new Solution0972_EqualRationalNumbers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "0.(52)", t = "0.5(25)"
        // Output: true
        String S = "0.(52)";
        String T = "0.5(25)";
        boolean expected = true;

        boolean actual = solution.isRationalEqual(S, T);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0.1666(6)", t = "0.166(66)"
        // Output: true
        String S = "0.1666(6)";
        String T = "0.166(66)";
        boolean expected = true;

        boolean actual = solution.isRationalEqual(S, T);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "0.9(9)", t = "1."
        // Output: true
        String S = "0.9(9)";
        String T = "1.";
        boolean expected = true;

        boolean actual = solution.isRationalEqual(S, T);

        assertEquals(expected, actual);
    }
}
