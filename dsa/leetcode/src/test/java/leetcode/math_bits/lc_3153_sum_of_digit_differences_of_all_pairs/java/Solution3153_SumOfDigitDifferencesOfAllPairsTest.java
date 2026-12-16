package leetcode.math_bits.lc_3153_sum_of_digit_differences_of_all_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3153_SumOfDigitDifferencesOfAllPairs}.
 * Problem: Sum of Digit Differences of All Pairs - https://leetcode.com/problems/sum-of-digit-differences-of-all-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3153_SumOfDigitDifferencesOfAllPairsTest {

    private final Solution3153_SumOfDigitDifferencesOfAllPairs solution = new Solution3153_SumOfDigitDifferencesOfAllPairs();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [13,23,12]
        // Output: 4
        int[] nums = new int[]{13, 23, 12};
        long expected = 4L;

        long actual = solution.sumDigitDifferences(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,10,10,10]
        // Output: 0
        int[] nums = new int[]{10, 10, 10, 10};
        long expected = 0L;

        long actual = solution.sumDigitDifferences(nums);

        assertEquals(expected, actual);
    }
}
