package leetcode.dp.lc_3519_count_numbers_with_non_decreasing_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3519_CountNumbersWithNonDecreasingDigits_Approach2}.
 * Problem: Count Numbers with Non-Decreasing Digits - https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3519_CountNumbersWithNonDecreasingDigits_Approach2Test {

    private final Solution3519_CountNumbersWithNonDecreasingDigits_Approach2 solution = new Solution3519_CountNumbersWithNonDecreasingDigits_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  l = "23", r = "28", b = 8
        // Output: 3
        String left = "23";
        String right = "28";
        int base = 8;
        int expected = 3;

        int actual = solution.countNumbers(left, right, base);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  l = "2", r = "7", b = 2
        // Output: 2
        String left = "2";
        String right = "7";
        int base = 2;
        int expected = 2;

        int actual = solution.countNumbers(left, right, base);

        assertEquals(expected, actual);
    }
}
