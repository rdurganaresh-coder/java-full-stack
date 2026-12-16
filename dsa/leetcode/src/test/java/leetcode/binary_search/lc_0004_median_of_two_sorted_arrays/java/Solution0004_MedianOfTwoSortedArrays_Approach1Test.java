package leetcode.binary_search.lc_0004_median_of_two_sorted_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0004_MedianOfTwoSortedArrays_Approach1}.
 * Problem: Median of Two Sorted Arrays - https://leetcode.com/problems/median-of-two-sorted-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0004_MedianOfTwoSortedArrays_Approach1Test {

    private final Solution0004_MedianOfTwoSortedArrays_Approach1 solution = new Solution0004_MedianOfTwoSortedArrays_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,3], nums2 = [2]
        // Output: 2.00000
        int[] nums1 = new int[]{1, 3};
        int[] nums2 = new int[]{2};
        double expected = 2.0;

        double actual = solution.findMedianSortedArrays(nums1, nums2);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,2], nums2 = [3,4]
        // Output: 2.50000
        int[] nums1 = new int[]{1, 2};
        int[] nums2 = new int[]{3, 4};
        double expected = 2.5;

        double actual = solution.findMedianSortedArrays(nums1, nums2);

        assertEquals(expected, actual, 1e-5);
    }
}
