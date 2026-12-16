package leetcode.dp.lc_0689_maximum_sum_of_3_non_overlapping_subarrays.java;

// Problem: Maximum Sum of 3 Non-Overlapping Subarrays
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #689 - Maximum Sum of 3 Non-Overlapping Subarrays (Hard)
 *
 * Given an integer array nums and an integer k, find three non-overlapping subarrays of length k with
 * maximum sum and return them.
 *
 * Return the result as a list of indices representing the starting position of each interval (0-indexed).
 * If there are multiple answers, return the lexicographically smallest one.
 *
 * Example 1:
 *
 * Input: nums = [1,2,1,2,6,7,5,1], k = 2
 * Output: [0,3,5]
 * Explanation: Subarrays [1, 2], [2, 6], [7, 5] correspond to the starting indices [0, 3, 5].
 * We could have also taken [2, 1], but an answer of [1, 3, 5] would be lexicographically larger.
 *
 * Example 2:
 *
 * Input: nums = [1,2,1,2,1,2,1,2,1], k = 2
 * Output: [0,2,4]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 2 * 10^4
 *
 * - 1 <= nums[i] < 2^16
 *
 * - 1 <= k <= floor(nums.length / 3)
 */
public class Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2 {

    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;

        // Prefix sum array to calculate sum of any subarray in constant time
        int[] prefixSum = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i - 1];
        }

        // Arrays to store the best sum and starting indices for up to 3 subarrays
        int[][] bestSum = new int[4][n + 1];
        int[][] bestIndex = new int[4][n + 1];

        // Compute the best sum and indices for 1, 2, and 3 subarrays
        for (int subarrayCount = 1; subarrayCount <= 3; subarrayCount++) {
            for (int endIndex = k * subarrayCount; endIndex <= n; endIndex++) {
                int currentSum =
                    prefixSum[endIndex] -
                    prefixSum[endIndex - k] +
                    bestSum[subarrayCount - 1][endIndex - k];

                // Check if the current configuration gives a better sum
                if (currentSum > bestSum[subarrayCount][endIndex - 1]) {
                    bestSum[subarrayCount][endIndex] = currentSum;
                    bestIndex[subarrayCount][endIndex] = endIndex - k;
                } else {
                    bestSum[subarrayCount][endIndex] =
                        bestSum[subarrayCount][endIndex - 1];
                    bestIndex[subarrayCount][endIndex] =
                        bestIndex[subarrayCount][endIndex - 1];
                }
            }
        }

        // Trace back the indices of the three subarrays
        int[] result = new int[3];
        int currentEnd = n;
        for (int subarrayIndex = 3; subarrayIndex >= 1; subarrayIndex--) {
            result[subarrayIndex - 1] = bestIndex[subarrayIndex][currentEnd];
            currentEnd = result[subarrayIndex - 1];
        }

        return result;
    }
}
