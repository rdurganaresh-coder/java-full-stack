package leetcode.dp.lc_0357_count_numbers_with_unique_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0357_CountNumbersWithUniqueDigits}.
 * Problem: Count Numbers with Unique Digits - https://leetcode.com/problems/count-numbers-with-unique-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0357_CountNumbersWithUniqueDigitsTest {

    private final Solution0357_CountNumbersWithUniqueDigits solution = new Solution0357_CountNumbersWithUniqueDigits();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: 91
        int n = 2;
        int expected = 91;

        int actual = solution.countNumbersWithUniqueDigits(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 0
        // Output: 1
        int n = 0;
        int expected = 1;

        int actual = solution.countNumbersWithUniqueDigits(n);

        assertEquals(expected, actual);
    }
}
