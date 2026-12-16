package leetcode.dp.lc_0788_rotated_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0788_RotatedDigits_Approach1}.
 * Problem: Rotated Digits - https://leetcode.com/problems/rotated-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0788_RotatedDigits_Approach1Test {

    private final Solution0788_RotatedDigits_Approach1 solution = new Solution0788_RotatedDigits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10
        // Output: 4
        int n = 10;
        int expected = 4;

        int actual = solution.rotatedDigits(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 0
        int n = 1;
        int expected = 0;

        int actual = solution.rotatedDigits(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2
        // Output: 1
        int n = 2;
        int expected = 1;

        int actual = solution.rotatedDigits(n);

        assertEquals(expected, actual);
    }
}
