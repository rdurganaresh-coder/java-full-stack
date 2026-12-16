package leetcode.math_bits.lc_0013_roman_to_integer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0013_RomanToInteger_Approach2}.
 * Problem: Roman to Integer - https://leetcode.com/problems/roman-to-integer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0013_RomanToInteger_Approach2Test {

    private final Solution0013_RomanToInteger_Approach2 solution = new Solution0013_RomanToInteger_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "III"
        // Output: 3
        String s = "III";
        int expected = 3;

        int actual = solution.romanToInt(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "LVIII"
        // Output: 58
        String s = "LVIII";
        int expected = 58;

        int actual = solution.romanToInt(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "MCMXCIV"
        // Output: 1994
        String s = "MCMXCIV";
        int expected = 1994;

        int actual = solution.romanToInt(s);

        assertEquals(expected, actual);
    }
}
