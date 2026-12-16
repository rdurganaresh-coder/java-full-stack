package leetcode.math_bits.lc_1318_minimum_flips_to_make_a_or_b_equal_to_c.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1318_MinimumFlipsToMakeAOrBEqualToC}.
 * Problem: Minimum Flips to Make a OR b Equal to c - https://leetcode.com/problems/minimum-flips-to-make-a-or-b-equal-to-c/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1318_MinimumFlipsToMakeAOrBEqualToCTest {

    private final Solution1318_MinimumFlipsToMakeAOrBEqualToC solution = new Solution1318_MinimumFlipsToMakeAOrBEqualToC();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = 2, b = 6, c = 5
        // Output: 3
        int a = 2;
        int b = 6;
        int c = 5;
        int expected = 3;

        int actual = solution.minFlips(a, b, c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = 4, b = 2, c = 7
        // Output: 1
        int a = 4;
        int b = 2;
        int c = 7;
        int expected = 1;

        int actual = solution.minFlips(a, b, c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  a = 1, b = 2, c = 3
        // Output: 0
        int a = 1;
        int b = 2;
        int c = 3;
        int expected = 0;

        int actual = solution.minFlips(a, b, c);

        assertEquals(expected, actual);
    }
}
