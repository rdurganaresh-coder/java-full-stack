package leetcode.math_bits.lc_2160_minimum_sum_of_four_digit_number_after_splitting_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1}.
 * Problem: Minimum Sum of Four Digit Number After Splitting Digits - https://leetcode.com/problems/minimum-sum-of-four-digit-number-after-splitting-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1Test {

    private final Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1 solution = new Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 2932
        // Output: 52
        int num = 2932;
        int expected = 52;

        int actual = solution.minimumSum(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 4009
        // Output: 13
        int num = 4009;
        int expected = 13;

        int actual = solution.minimumSum(num);

        assertEquals(expected, actual);
    }
}
