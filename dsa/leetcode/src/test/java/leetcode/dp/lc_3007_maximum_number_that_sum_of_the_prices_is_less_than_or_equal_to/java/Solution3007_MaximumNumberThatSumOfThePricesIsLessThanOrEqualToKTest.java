package leetcode.dp.lc_3007_maximum_number_that_sum_of_the_prices_is_less_than_or_equal_to.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK}.
 * Problem: Maximum Number That Sum of the Prices Is Less Than or Equal to K - https://leetcode.com/problems/maximum-number-that-sum-of-the-prices-is-less-than-or-equal-to-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToKTest {

    private final Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK solution = new Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 9, x = 1
        // Output: 6
        long threshold = 9L;
        int divisor = 1;
        long expected = 6L;

        long actual = solution.findMaximumNumber(threshold, divisor);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 7, x = 2
        // Output: 9
        long threshold = 7L;
        int divisor = 2;
        long expected = 9L;

        long actual = solution.findMaximumNumber(threshold, divisor);

        assertEquals(expected, actual);
    }
}
