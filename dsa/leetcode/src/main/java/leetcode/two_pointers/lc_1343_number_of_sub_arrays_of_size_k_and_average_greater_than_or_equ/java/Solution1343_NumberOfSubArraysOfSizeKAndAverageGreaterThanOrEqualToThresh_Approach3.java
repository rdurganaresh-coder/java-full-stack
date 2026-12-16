package leetcode.two_pointers.lc_1343_number_of_sub_arrays_of_size_k_and_average_greater_than_or_equ.java;

// Problem: Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1343 - Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold (Medium)
 *
 * Given an array of integers arr and two integers k and threshold, return the number of sub-arrays of size
 * k and average greater than or equal to threshold.
 *
 * Example 1:
 *
 * Input: arr = [2,2,2,2,5,5,5,8], k = 3, threshold = 4
 * Output: 3
 * Explanation: Sub-arrays [2,5,5],[5,5,5] and [5,5,8] have averages 4, 5 and 6 respectively. All other sub-
 * arrays of size 3 have averages less than 4 (the threshold).
 *
 * Example 2:
 *
 * Input: arr = [11,13,17,23,29,31,7,5,2,3], k = 3, threshold = 5
 * Output: 6
 * Explanation: The first 6 sub-arrays of size 3 have averages greater than 5. Note that averages are not
 * integers.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^5
 *
 * - 1 <= arr[i] <= 10^4
 *
 * - 1 <= k <= arr.length
 *
 * - 0 <= threshold <= 10^4
 */
public class Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach3 {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int res = 0, currSum = 0;

        for (int i = 0; i < k - 1; i++) {
            currSum += arr[i];
        }

        for (int l = 0; l < arr.length - k + 1; l++) {
            currSum += arr[l + k - 1];
            if ((currSum / k) >= threshold) {
                res++;
            }
            currSum -= arr[l];
        }
        return res;
    }
}
