package leetcode.dp.lc_0689_maximum_sum_of_3_non_overlapping_subarrays.java;

// Problem: Maximum Sum of 3 Non-Overlapping Subarrays
// Approach 3/3: Official Editorial #3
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
public class Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3 {

    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;
        int maxSum = 0;

        // Prefix sum array to calculate sum of any subarray
        int[] prefixSum = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }

        // Arrays to store the best starting index for the left and right subarrays
        int[] leftMaxIndex = new int[n];
        int[] rightMaxIndex = new int[n];

        // Result array to store the starting indices of the three subarrays
        int[] result = new int[3];

        // Calculate the best starting index for the left subarray for each position
        for (
            int i = k, currentMaxSum = prefixSum[k] - prefixSum[0];
            i < n;
            i++
        ) {
            if (prefixSum[i + 1] - prefixSum[i + 1 - k] > currentMaxSum) {
                leftMaxIndex[i] = i + 1 - k;
                currentMaxSum = prefixSum[i + 1] - prefixSum[i + 1 - k];
            } else {
                leftMaxIndex[i] = leftMaxIndex[i - 1];
            }
        }

        // Calculate the best starting index for the right subarray for each position
        rightMaxIndex[n - k] = n - k;
        for (
            int i = n - k - 1, currentMaxSum = prefixSum[n] - prefixSum[n - k];
            i >= 0;
            i--
        ) {
            if (prefixSum[i + k] - prefixSum[i] >= currentMaxSum) {
                rightMaxIndex[i] = i;
                currentMaxSum = prefixSum[i + k] - prefixSum[i];
            } else {
                rightMaxIndex[i] = rightMaxIndex[i + 1];
            }
        }

        // Iterate over the middle subarray and calculate the total sum for all valid combinations
        for (int i = k; i <= n - 2 * k; i++) {
            int leftIndex = leftMaxIndex[i - 1];
            int rightIndex = rightMaxIndex[i + k];
            int totalSum =
                (prefixSum[i + k] - prefixSum[i]) +
                (prefixSum[leftIndex + k] - prefixSum[leftIndex]) +
                (prefixSum[rightIndex + k] - prefixSum[rightIndex]);

            if (totalSum > maxSum) {
                maxSum = totalSum;
                result[0] = leftIndex;
                result[1] = i;
                result[2] = rightIndex;
            }
        }

        return result;
    }
}
