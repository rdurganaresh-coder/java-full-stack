package leetcode.dp.lc_2771_longest_non_decreasing_subarray_from_two_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2771_LongestNonDecreasingSubarrayFromTwoArrays}.
 * Problem: Longest Non-decreasing Subarray From Two Arrays - https://leetcode.com/problems/longest-non-decreasing-subarray-from-two-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2771_LongestNonDecreasingSubarrayFromTwoArraysTest {

    private final Solution2771_LongestNonDecreasingSubarrayFromTwoArrays solution = new Solution2771_LongestNonDecreasingSubarrayFromTwoArrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [2,3,1], nums2 = [1,2,1]
        // Output: 2
        int[] nums1 = new int[]{2, 3, 1};
        int[] nums2 = new int[]{1, 2, 1};
        int expected = 2;

        int actual = solution.maxNonDecreasingLength(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,3,2,1], nums2 = [2,2,3,4]
        // Output: 4
        int[] nums1 = new int[]{1, 3, 2, 1};
        int[] nums2 = new int[]{2, 2, 3, 4};
        int expected = 4;

        int actual = solution.maxNonDecreasingLength(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [1,1], nums2 = [2,2]
        // Output: 2
        int[] nums1 = new int[]{1, 1};
        int[] nums2 = new int[]{2, 2};
        int expected = 2;

        int actual = solution.maxNonDecreasingLength(nums1, nums2);

        assertEquals(expected, actual);
    }
}
