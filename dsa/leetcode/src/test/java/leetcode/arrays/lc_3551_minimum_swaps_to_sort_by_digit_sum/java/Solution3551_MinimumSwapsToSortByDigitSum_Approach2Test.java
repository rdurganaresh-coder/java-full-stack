package leetcode.arrays.lc_3551_minimum_swaps_to_sort_by_digit_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3551_MinimumSwapsToSortByDigitSum_Approach2}.
 * Problem: Minimum Swaps to Sort by Digit Sum - https://leetcode.com/problems/minimum-swaps-to-sort-by-digit-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3551_MinimumSwapsToSortByDigitSum_Approach2Test {

    private final Solution3551_MinimumSwapsToSortByDigitSum_Approach2 solution = new Solution3551_MinimumSwapsToSortByDigitSum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [37,100]
        // Output: 1
        int[] nums = new int[]{37, 100};
        int expected = 1;

        int actual = solution.minSwaps(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [22,14,33,7]
        // Output: 0
        int[] nums = new int[]{22, 14, 33, 7};
        int expected = 0;

        int actual = solution.minSwaps(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [18,43,34,16]
        // Output: 2
        int[] nums = new int[]{18, 43, 34, 16};
        int expected = 2;

        int actual = solution.minSwaps(nums);

        assertEquals(expected, actual);
    }
}
