package leetcode.math_bits.lc_2544_alternating_digit_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2544_AlternatingDigitSum}.
 * Problem: Alternating Digit Sum - https://leetcode.com/problems/alternating-digit-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2544_AlternatingDigitSumTest {

    private final Solution2544_AlternatingDigitSum solution = new Solution2544_AlternatingDigitSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 521
        // Output: 4
        int n = 521;
        int expected = 4;

        int actual = solution.alternateDigitSum(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 111
        // Output: 1
        int n = 111;
        int expected = 1;

        int actual = solution.alternateDigitSum(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 886996
        // Output: 0
        int n = 886996;
        int expected = 0;

        int actual = solution.alternateDigitSum(n);

        assertEquals(expected, actual);
    }
}
