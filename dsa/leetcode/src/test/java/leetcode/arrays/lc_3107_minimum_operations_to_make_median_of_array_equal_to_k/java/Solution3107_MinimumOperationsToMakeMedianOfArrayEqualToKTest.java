package leetcode.arrays.lc_3107_minimum_operations_to_make_median_of_array_equal_to_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3107_MinimumOperationsToMakeMedianOfArrayEqualToK}.
 * Problem: Minimum Operations to Make Median of Array Equal to K - https://leetcode.com/problems/minimum-operations-to-make-median-of-array-equal-to-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3107_MinimumOperationsToMakeMedianOfArrayEqualToKTest {

    private final Solution3107_MinimumOperationsToMakeMedianOfArrayEqualToK solution = new Solution3107_MinimumOperationsToMakeMedianOfArrayEqualToK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,5,6,8,5], k = 4
        // Output: 2
        int[] nums = new int[]{2, 5, 6, 8, 5};
        int k = 4;
        long expected = 2L;

        long actual = solution.minOperationsToMakeMedianK(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,5,6,8,5], k = 7
        // Output: 3
        int[] nums = new int[]{2, 5, 6, 8, 5};
        int k = 7;
        long expected = 3L;

        long actual = solution.minOperationsToMakeMedianK(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4,5,6], k = 4
        // Output: 0
        int[] nums = new int[]{1, 2, 3, 4, 5, 6};
        int k = 4;
        long expected = 0L;

        long actual = solution.minOperationsToMakeMedianK(nums, k);

        assertEquals(expected, actual);
    }
}
