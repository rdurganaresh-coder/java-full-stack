package leetcode.binary_search.lc_2040_kth_smallest_product_of_two_sorted_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3}.
 * Problem: Kth Smallest Product of Two Sorted Arrays - https://leetcode.com/problems/kth-smallest-product-of-two-sorted-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3Test {

    private final Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3 solution = new Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [2,5], nums2 = [3,4], k = 2
        // Output: 8
        int[] nums1 = new int[]{2, 5};
        int[] nums2 = new int[]{3, 4};
        long k = 2L;
        long expected = 8L;

        long actual = solution.kthSmallestProduct(nums1, nums2, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [-4,-2,0,3], nums2 = [2,4], k = 6
        // Output: 0
        int[] nums1 = new int[]{-4, -2, 0, 3};
        int[] nums2 = new int[]{2, 4};
        long k = 6L;
        long expected = 0L;

        long actual = solution.kthSmallestProduct(nums1, nums2, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [-2,-1,0,1,2], nums2 = [-3,-1,2,4,5], k = 3
        // Output: -6
        int[] nums1 = new int[]{-2, -1, 0, 1, 2};
        int[] nums2 = new int[]{-3, -1, 2, 4, 5};
        long k = 3L;
        long expected = -6L;

        long actual = solution.kthSmallestProduct(nums1, nums2, k);

        assertEquals(expected, actual);
    }
}
