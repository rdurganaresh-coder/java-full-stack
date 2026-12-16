package leetcode.dp.lc_0978_longest_turbulent_subarray.java;

// Problem: Longest Turbulent Subarray
// Approach 1/3: Official Editorial #1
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
public class Solution0978_LongestTurbulentSubarray_Approach1 {
    public int maxTurbulenceSize(int[] A) {
        int N = A.length;
        int ans = 1;
        int anchor = 0;

        for (int i = 1; i < N; ++i) {
            int c = Integer.compare(A[i-1], A[i]);
            if (c == 0) {
                anchor = i;
            } else if (i == N-1 || c * Integer.compare(A[i], A[i+1]) != -1) {
                ans = Math.max(ans, i - anchor + 1);
                anchor = i;
            }
        }

        return ans;
    }
}
