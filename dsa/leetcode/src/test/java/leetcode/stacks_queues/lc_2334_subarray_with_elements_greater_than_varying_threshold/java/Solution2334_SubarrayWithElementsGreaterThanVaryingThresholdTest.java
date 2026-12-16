package leetcode.stacks_queues.lc_2334_subarray_with_elements_greater_than_varying_threshold.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold}.
 * Problem: Subarray With Elements Greater Than Varying Threshold - https://leetcode.com/problems/subarray-with-elements-greater-than-varying-threshold/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2334_SubarrayWithElementsGreaterThanVaryingThresholdTest {

    private final Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold solution = new Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,4,3,1], threshold = 6
        // Output: 3
        int[] nums = new int[]{1, 3, 4, 3, 1};
        int threshold = 6;
        int expected = 3;

        int actual = solution.validSubarraySize(nums, threshold);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,5,6,5,8], threshold = 7
        // Output: 1
        int[] nums = new int[]{6, 5, 6, 5, 8};
        int threshold = 7;
        int expected = 1;

        int actual = solution.validSubarraySize(nums, threshold);

        assertEquals(expected, actual);
    }
}
