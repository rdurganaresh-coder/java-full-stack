package leetcode.dp.lc_0978_longest_turbulent_subarray.java;

// Problem: Longest Turbulent Subarray
// Approach 2/3: Easiest Approach 0ms runtime | Beats 100% 💯 | All language Codes✅
// Source: https://leetcode.com/problems/longest-turbulent-subarray/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #978 - Longest Turbulent Subarray (Medium)
 *
 * Given an integer array arr, return the length of a maximum size turbulent subarray of arr.
 *
 * A subarray is turbulent if the comparison sign flips between each adjacent pair of elements in the subarray.
 *
 * More formally, a subarray [arr[i], arr[i + 1], ..., arr[j]] of arr is said to be turbulent if and only if:
 *
 * - For i <= k < j:
 *
 * - arr[k] > arr[k + 1] when k is odd, and
 *
 * - arr[k] < arr[k + 1] when k is even.
 *
 * - Or, for i <= k < j:
 *
 * - arr[k] > arr[k + 1] when k is even, and
 *
 * - arr[k] < arr[k + 1] when k is odd.
 *
 * Example 1:
 *
 * Input: arr = [9,4,2,10,7,8,8,1,9]
 * Output: 5
 * Explanation: arr[1] > arr[2] < arr[3] > arr[4] < arr[5]
 *
 * Example 2:
 *
 * Input: arr = [4,8,12,16]
 * Output: 2
 *
 * Example 3:
 *
 * Input: arr = [100]
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 4 * 10^4
 *
 * - 0 <= arr[i] <= 10^9
 */
public class Solution0978_LongestTurbulentSubarray_Approach2 {
    public int maxTurbulenceSize(int[] arr) {
        int len = 1, l = 0, sign = -1;
        for (int r = 1; r < arr.length; r++) {
            if (arr[r-1] > arr[r] && sign != 0)
                sign = 0;
            else if (arr[r] > arr[r-1] && sign != 1)
                sign = 1;
            else if (arr[r] == arr[r-1])
                l = r;
            else {
                l = r - 1;
                sign = arr[r-1] > arr[r] ? 0 : 1;
            }
            len = Math.max(len, r - l + 1);
        }
        return len;
    }
