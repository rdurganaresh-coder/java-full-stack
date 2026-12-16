package leetcode.dp.lc_1012_numbers_with_repeated_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1012_NumbersWithRepeatedDigits_Approach1}.
 * Problem: Numbers With Repeated Digits - https://leetcode.com/problems/numbers-with-repeated-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1012_NumbersWithRepeatedDigits_Approach1Test {

    private final Solution1012_NumbersWithRepeatedDigits_Approach1 solution = new Solution1012_NumbersWithRepeatedDigits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 20
        // Output: 1
        int n = 20;
        int expected = 1;

        int actual = solution.numDupDigitsAtMostN(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 100
        // Output: 10
        int n = 100;
        int expected = 10;

        int actual = solution.numDupDigitsAtMostN(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 1000
        // Output: 262
        int n = 1000;
        int expected = 262;

        int actual = solution.numDupDigitsAtMostN(n);

        assertEquals(expected, actual);
    }
}
