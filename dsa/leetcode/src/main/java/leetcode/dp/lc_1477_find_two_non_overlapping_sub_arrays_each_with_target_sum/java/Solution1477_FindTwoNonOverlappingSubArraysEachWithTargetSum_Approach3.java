package leetcode.dp.lc_1477_find_two_non_overlapping_sub_arrays_each_with_target_sum.java;

// Problem: Find Two Non-overlapping Sub-arrays Each With Target Sum
// Approach 3/3: Beats 100 % ✅ | No BS + Easy explanation With Breakdown💯 | Sliding Window + 1D DP
// Source: https://leetcode.com/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1477 - Find Two Non-overlapping Sub-arrays Each With Target Sum (Medium)
 *
 * You are given an array of integers arr and an integer target.
 *
 * You have to find two non-overlapping sub-arrays of arr each with a sum equal target. There can be
 * multiple answers so you have to find an answer where the sum of the lengths of the two sub-arrays is
 * minimum.
 *
 * Return the minimum sum of the lengths of the two required sub-arrays, or return -1 if you cannot find
 * such two sub-arrays.
 *
 * Example 1:
 *
 * Input: arr = [3,2,2,4,3], target = 3
 * Output: 2
 * Explanation: Only two sub-arrays have sum = 3 ([3] and [3]). The sum of their lengths is 2.
 *
 * Example 2:
 *
 * Input: arr = [7,3,4,7], target = 7
 * Output: 2
 * Explanation: Although we have three non-overlapping sub-arrays of sum = 7 ([7], [3,4] and [7]), but we
 * will choose the first and third sub-arrays as the sum of their lengths is 2.
 *
 * Example 3:
 *
 * Input: arr = [4,3,2,6,2,3,4], target = 6
 * Output: -1
 * Explanation: We have only one sub-array of sum = 6.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^5
 *
 * - 1 <= arr[i] <= 1000
 *
 * - 1 <= target <= 10^8
 */
public class Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach3 {
    public int minSumOfLengths(int[] arr, int target) {

        int n = arr.length;
        int INF = n + 1;

        int[] dp = new int[n];

        for (int i = 0; i < n; i++) {
            dp[i] = INF;
        }

        int left = 0;
        int sum = 0;
        int ans = INF;

        for (int right = 0; right < n; right++) {

            sum += arr[right];

            while (sum > target) {
                sum -= arr[left];
                left++;
            }

            if (sum == target) {

                int len = right - left + 1;

                if (left > 0 && dp[left - 1] != INF) {
                    ans = Math.min(ans, len + dp[left - 1]);
                }

                dp[right] = len;
            }

            if (right > 0) {
                dp[right] = Math.min(dp[right], dp[right - 1]);
            }
        }

        return ans == INF ? -1 : ans;
    }
}
