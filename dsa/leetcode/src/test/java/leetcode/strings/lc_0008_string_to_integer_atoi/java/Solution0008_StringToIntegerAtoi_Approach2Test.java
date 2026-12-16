package leetcode.strings.lc_0008_string_to_integer_atoi.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0008_StringToIntegerAtoi_Approach2}.
 * Problem: String to Integer (atoi) - https://leetcode.com/problems/string-to-integer-atoi/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0008_StringToIntegerAtoi_Approach2Test {

    private final Solution0008_StringToIntegerAtoi_Approach2 solution = new Solution0008_StringToIntegerAtoi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "42"
        // Output: 42
        String s = "42";
        int expected = 42;

        int actual = solution.myAtoi(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = " -042"
        // Output: -42
        String s = " -042";
        int expected = -42;

        int actual = solution.myAtoi(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1337c0d3"
        // Output: 1337
        String s = "1337c0d3";
        int expected = 1337;

        int actual = solution.myAtoi(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  s = "0-1"
        // Output: 0
        String s = "0-1";
        int expected = 0;

        int actual = solution.myAtoi(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 5")
    void example5() {
        // Input:  s = "words and 987"
        // Output: 0
        String s = "words and 987";
        int expected = 0;

        int actual = solution.myAtoi(s);

        assertEquals(expected, actual);
    }
}
