package leetcode.heaps.lc_2342_max_sum_of_a_pair_with_equal_sum_of_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3}.
 * Problem: Max Sum of a Pair With Equal Sum of Digits - https://leetcode.com/problems/max-sum-of-a-pair-with-equal-sum-of-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3Test {

    private final Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3 solution = new Solution2342_MaxSumOfAPairWithEqualSumOfDigits_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [18,43,36,13,7]
        // Output: 54
        int[] nums = new int[]{18, 43, 36, 13, 7};
        int expected = 54;

        int actual = solution.maximumSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,12,19,14]
        // Output: -1
        int[] nums = new int[]{10, 12, 19, 14};
        int expected = -1;

        int actual = solution.maximumSum(nums);

        assertEquals(expected, actual);
    }
}
