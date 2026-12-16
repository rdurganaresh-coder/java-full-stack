package leetcode.math_bits.lc_0693_binary_number_with_alternating_bits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0693_BinaryNumberWithAlternatingBits_Approach3}.
 * Problem: Binary Number with Alternating Bits - https://leetcode.com/problems/binary-number-with-alternating-bits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0693_BinaryNumberWithAlternatingBits_Approach3Test {

    private final Solution0693_BinaryNumberWithAlternatingBits_Approach3 solution = new Solution0693_BinaryNumberWithAlternatingBits_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: true
        int n = 5;
        boolean expected = true;

        boolean actual = solution.hasAlternatingBits(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7
        // Output: false
        int n = 7;
        boolean expected = false;

        boolean actual = solution.hasAlternatingBits(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 11
        // Output: false
        int n = 11;
        boolean expected = false;

        boolean actual = solution.hasAlternatingBits(n);

        assertEquals(expected, actual);
    }
}
