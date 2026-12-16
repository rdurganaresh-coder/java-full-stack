package leetcode.math_bits.lc_2180_count_integers_with_even_digit_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2180_CountIntegersWithEvenDigitSum}.
 * Problem: Count Integers With Even Digit Sum - https://leetcode.com/problems/count-integers-with-even-digit-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2180_CountIntegersWithEvenDigitSumTest {

    private final Solution2180_CountIntegersWithEvenDigitSum solution = new Solution2180_CountIntegersWithEvenDigitSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 4
        // Output: 2
        int num = 4;
        int expected = 2;

        int actual = solution.countEven(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 30
        // Output: 14
        int num = 30;
        int expected = 14;

        int actual = solution.countEven(num);

        assertEquals(expected, actual);
    }
}
