package leetcode.arrays.lc_1413_minimum_value_to_get_positive_step_by_step_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1413_MinimumValueToGetPositiveStepByStepSum}.
 * Problem: Minimum Value to Get Positive Step by Step Sum - https://leetcode.com/problems/minimum-value-to-get-positive-step-by-step-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1413_MinimumValueToGetPositiveStepByStepSumTest {

    private final Solution1413_MinimumValueToGetPositiveStepByStepSum solution = new Solution1413_MinimumValueToGetPositiveStepByStepSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-3,2,-3,4,2]
        // Output: 5
        int[] nums = new int[]{-3, 2, -3, 4, 2};
        int expected = 5;

        int actual = solution.minStartValue(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2]
        // Output: 1
        int[] nums = new int[]{1, 2};
        int expected = 1;

        int actual = solution.minStartValue(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,-2,-3]
        // Output: 5
        int[] nums = new int[]{1, -2, -3};
        int expected = 5;

        int actual = solution.minStartValue(nums);

        assertEquals(expected, actual);
    }
}
