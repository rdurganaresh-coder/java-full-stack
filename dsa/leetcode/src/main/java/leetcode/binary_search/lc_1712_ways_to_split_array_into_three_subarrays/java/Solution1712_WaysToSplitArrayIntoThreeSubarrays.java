package leetcode.binary_search.lc_1712_ways_to_split_array_into_three_subarrays.java;

// Problem: Ways to Split Array Into Three Subarrays
// Approach 1/1: Solution approach: Ways to split array into three subarray
// Source: https://leetcode.com/problems/ways-to-split-array-into-three-subarrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1712 - Ways to Split Array Into Three Subarrays (Medium)
 *
 * A split of an integer array is good if:
 *
 * - The array is split into three non-empty contiguous subarrays - named left, mid, right respectively from
 * left to right.
 *
 * - The sum of the elements in left is less than or equal to the sum of the elements in mid, and the sum of
 * the elements in mid is less than or equal to the sum of the elements in right.
 *
 * Given nums, an array of non-negative integers, return the number of good ways to split nums. As the
 * number may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums = [1,1,1]
 * Output: 1
 * Explanation: The only good way to split nums is [1] [1] [1].
 *
 * Example 2:
 *
 * Input: nums = [1,2,2,2,5,0]
 * Output: 3
 * Explanation: There are three good ways of splitting nums:
 * [1] [2] [2,2,5,0]
 * [1] [2,2] [2,5,0]
 * [1,2] [2,2] [5,0]
 *
 * Example 3:
 *
 * Input: nums = [3,2,1]
 * Output: 0
 * Explanation: There is no good way to split nums.
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 10^4
 */
public class Solution1712_WaysToSplitArrayIntoThreeSubarrays {
    public int waysToSplit(int[] nums) {
        int MOD = 1_000_000_007;
        int n = nums.length;

        // Step 1: Build prefix sum array
        int[] prefix = new int[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        int totalWays = 0;

        // Step 2: Iterate through the first cut position (i)
        // i is the end index of the left subarray
        for (int i = 0; i < n - 2; i++) {
            int leftSum = prefix[i];

            // Step 3a: Binary search to find first valid j (start of right subarray)
            int low = i + 1;
            int high = n - 2;
            int first = -1;

            while (low <= high) {
                int mid = low + (high - low) / 2;
                int midSum = prefix[mid] - prefix[i];

                if (midSum >= leftSum) {
                    // Valid mid found; try to find an earlier one
                    first = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            // If no valid j found, skip this i
            if (first == -1) continue;

            // Step 3b: Binary search to find last valid j
            low = first;
            high = n - 2;
            int last = -1;

            while (low <= high) {
                int mid = low + (high - low) / 2;
                int midSum = prefix[mid] - prefix[i];
                int rightSum = prefix[n - 1] - prefix[mid];

                if (midSum <= rightSum) {
                    // Valid mid found; try to find a later one
                    last = mid;
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            // Step 4: Add number of valid splits for this i
            if (last != -1) {
                totalWays = (totalWays + (last - first + 1)) % MOD;
            }
        }

        return totalWays;
    }
}
