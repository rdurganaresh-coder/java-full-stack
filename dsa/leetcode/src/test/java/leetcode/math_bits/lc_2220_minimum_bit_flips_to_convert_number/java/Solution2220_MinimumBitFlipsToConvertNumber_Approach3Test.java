package leetcode.math_bits.lc_2220_minimum_bit_flips_to_convert_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2220_MinimumBitFlipsToConvertNumber_Approach3}.
 * Problem: Minimum Bit Flips to Convert Number - https://leetcode.com/problems/minimum-bit-flips-to-convert-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2220_MinimumBitFlipsToConvertNumber_Approach3Test {

    private final Solution2220_MinimumBitFlipsToConvertNumber_Approach3 solution = new Solution2220_MinimumBitFlipsToConvertNumber_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  start = 10, goal = 7
        // Output: 3
        int start = 10;
        int goal = 7;
        int expected = 3;

        int actual = solution.minBitFlips(start, goal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  start = 3, goal = 4
        // Output: 3
        int start = 3;
        int goal = 4;
        int expected = 3;

        int actual = solution.minBitFlips(start, goal);

        assertEquals(expected, actual);
    }
}
