package leetcode.binary_search.lc_0852_peak_index_in_a_mountain_array.java;

// Problem: Peak Index in a Mountain Array
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/peak-index-in-a-mountain-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #852 - Peak Index in a Mountain Array (Medium)
 *
 * You are given an integer mountain array arr of length n where the values increase to a peak element and
 * then decrease.
 *
 * Return the index of the peak element.
 *
 * Your task is to solve it in O(log(n)) time complexity.
 *
 * Example 1:
 *
 * Input: arr = [0,1,0]
 *
 * Output: 1
 *
 * Example 2:
 *
 * Input: arr = [0,2,1,0]
 *
 * Output: 1
 *
 * Example 3:
 *
 * Input: arr = [0,10,5,2]
 *
 * Output: 1
 *
 * Constraints:
 *
 * - 3 <= arr.length <= 10^5
 *
 * - 0 <= arr[i] <= 10^6
 *
 * - arr is guaranteed to be a mountain array.
 */
public class Solution0852_PeakIndexInAMountainArray_Approach3 {

    public int peakIndexInMountainArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        int res = -1;

        while (left <= right) {
            int mid = left + (right - left + 1) / 2;

            if (arr[mid - 1] <= arr[mid]) {
                left = mid + 1;
                res = mid;
            } else {
                right = mid - 1;
            }
        }

        return res;
    }
}
