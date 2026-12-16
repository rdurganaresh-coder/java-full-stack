package leetcode.two_pointers.lc_2760_longest_even_odd_subarray_with_threshold.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2760_LongestEvenOddSubarrayWithThreshold}.
 * Problem: Longest Even Odd Subarray With Threshold - https://leetcode.com/problems/longest-even-odd-subarray-with-threshold/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2760_LongestEvenOddSubarrayWithThresholdTest {

    private final Solution2760_LongestEvenOddSubarrayWithThreshold solution = new Solution2760_LongestEvenOddSubarrayWithThreshold();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,5,4], threshold = 5
        // Output: 3
        int[] nums = new int[]{3, 2, 5, 4};
        int threshold = 5;
        int expected = 3;

        int actual = solution.longestAlternatingSubarray(nums, threshold);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2], threshold = 2
        // Output: 1
        int[] nums = new int[]{1, 2};
        int threshold = 2;
        int expected = 1;

        int actual = solution.longestAlternatingSubarray(nums, threshold);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,3,4,5], threshold = 4
        // Output: 3
        int[] nums = new int[]{2, 3, 4, 5};
        int threshold = 4;
        int expected = 3;

        int actual = solution.longestAlternatingSubarray(nums, threshold);

        assertEquals(expected, actual);
    }
}
