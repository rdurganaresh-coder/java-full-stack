package leetcode.trees.lc_3117_minimum_sum_of_values_by_dividing_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3117_MinimumSumOfValuesByDividingArray}.
 * Problem: Minimum Sum of Values by Dividing Array - https://leetcode.com/problems/minimum-sum-of-values-by-dividing-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3117_MinimumSumOfValuesByDividingArrayTest {

    private final Solution3117_MinimumSumOfValuesByDividingArray solution = new Solution3117_MinimumSumOfValuesByDividingArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4,3,3,2], andValues = [0,3,3,2]
        // Output: 12
        int[] nums = new int[]{1, 4, 3, 3, 2};
        int[] andValues = new int[]{0, 3, 3, 2};
        int expected = 12;

        int actual = solution.minimumValueSum(nums, andValues);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,5,7,7,7,5], andValues = [0,7,5]
        // Output: 17
        int[] nums = new int[]{2, 3, 5, 7, 7, 7, 5};
        int[] andValues = new int[]{0, 7, 5};
        int expected = 17;

        int actual = solution.minimumValueSum(nums, andValues);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4], andValues = [2]
        // Output: -1
        int[] nums = new int[]{1, 2, 3, 4};
        int[] andValues = new int[]{2};
        int expected = -1;

        int actual = solution.minimumValueSum(nums, andValues);

        assertEquals(expected, actual);
    }
}
