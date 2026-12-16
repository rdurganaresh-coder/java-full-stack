package leetcode.math_bits.lc_2535_difference_between_element_sum_and_digit_sum_of_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray}.
 * Problem: Difference Between Element Sum and Digit Sum of an Array - https://leetcode.com/problems/difference-between-element-sum-and-digit-sum-of-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArrayTest {

    private final Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray solution = new Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,15,6,3]
        // Output: 9
        int[] nums = new int[]{1, 15, 6, 3};
        int expected = 9;

        int actual = solution.differenceOfSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 0
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 0;

        int actual = solution.differenceOfSum(nums);

        assertEquals(expected, actual);
    }
}
