package leetcode.binary_search.lc_0004_median_of_two_sorted_arrays.java;

// Problem: Median of Two Sorted Arrays
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/median-of-two-sorted-arrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #4 - Median of Two Sorted Arrays (Hard)
 *
 * Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted
 * arrays.
 *
 * The overall run time complexity should be O(log (m+n)).
 *
 * Example 1:
 *
 * Input: nums1 = [1,3], nums2 = [2]
 * Output: 2.00000
 * Explanation: merged array = [1,2,3] and median is 2.
 *
 * Example 2:
 *
 * Input: nums1 = [1,2], nums2 = [3,4]
 * Output: 2.50000
 * Explanation: merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.
 *
 * Constraints:
 *
 * - nums1.length == m
 *
 * - nums2.length == n
 *
 * - 0 <= m <= 1000
 *
 * - 0 <= n <= 1000
 *
 * - 1 <= m + n <= 2000
 *
 * - -10^6 <= nums1[i], nums2[i] <= 10^6
 */
public class Solution0004_MedianOfTwoSortedArrays_Approach1 {
    private int p1 = 0, p2 = 0;

    // Get the smaller value between nums1[p1] and nums2[p2] and move the pointer forwards.

    private int getMin(int[] nums1, int[] nums2) {
        if (p1 < nums1.length && p2 < nums2.length) {
            return nums1[p1] < nums2[p2] ? nums1[p1++] : nums2[p2++];
        } else if (p1 < nums1.length) {
            return nums1[p1++];
        } else if (p2 < nums2.length) {
            return nums2[p2++];
        }
        return -1;
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        if ((m + n) % 2 == 0) {
            for (int i = 0; i < (m + n) / 2 - 1; ++i) {
                int tmp = getMin(nums1, nums2);
            }
            return (double) (getMin(nums1, nums2) + getMin(nums1, nums2)) / 2;
        } else {
            for (int i = 0; i < (m + n) / 2; ++i) {
                int tmp = getMin(nums1, nums2);
            }
            return getMin(nums1, nums2);
        }
    }
}
