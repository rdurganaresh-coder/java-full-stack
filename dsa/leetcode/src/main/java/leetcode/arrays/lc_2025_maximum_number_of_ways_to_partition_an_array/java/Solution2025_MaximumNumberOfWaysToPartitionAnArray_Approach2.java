package leetcode.arrays.lc_2025_maximum_number_of_ways_to_partition_an_array.java;

// Problem: Maximum Number of Ways to Partition an Array
// Approach 2/2: Java O(n) Solution
// Source: https://leetcode.com/problems/maximum-number-of-ways-to-partition-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2025 - Maximum Number of Ways to Partition an Array (Hard)
 *
 * You are given a 0-indexed integer array nums of length n. The number of ways to partition nums is the
 * number of pivot indices that satisfy both conditions:
 *
 * - 1 <= pivot < n
 *
 * - nums[0] + nums[1] + ... + nums[pivot - 1] == nums[pivot] + nums[pivot + 1] + ... + nums[n - 1]
 *
 * You are also given an integer k. You can choose to change the value of one element of nums to k, or to
 * leave the array unchanged.
 *
 * Return the maximum possible number of ways to partition nums to satisfy both conditions after changing at
 * most one element.
 *
 * Example 1:
 *
 * Input: nums = [2,-1,2], k = 3
 * Output: 1
 * Explanation: One optimal approach is to change nums[0] to k. The array becomes [3,-1,2].
 * There is one way to partition the array:
 * - For pivot = 2, we have the partition [3,-1 | 2]: 3 + -1 == 2.
 *
 * Example 2:
 *
 * Input: nums = [0,0,0], k = 1
 * Output: 2
 * Explanation: The optimal approach is to leave the array unchanged.
 * There are two ways to partition the array:
 * - For pivot = 1, we have the partition [0 | 0,0]: 0 == 0 + 0.
 * - For pivot = 2, we have the partition [0,0 | 0]: 0 + 0 == 0.
 *
 * Example 3:
 *
 * Input: nums = [22,4,-25,-20,-15,15,-16,7,19,-10,0,-13,-14], k = -33
 * Output: 4
 * Explanation: One optimal approach is to change nums[2] to k. The array becomes
 * [22,4,-33,-20,-15,15,-16,7,19,-10,0,-13,-14].
 * There are four ways to partition the array.
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 2 <= n <= 10^5
 *
 * - -10^5 <= k, nums[i] <= 10^5
 */
public class Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2 {
    public int waysToPartition(int[] nums, int k) {
        int n = nums.length;
        long prefix[] = new long[n];
        long suffix[] = new long[n];
        prefix[0] = nums[0];
        suffix[n - 1] = nums[n - 1];

        // Compute prefix and suffix sums
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }

        Map<Long, Long> left = new HashMap<>();  // Stores differences for left part
        Map<Long, Long> right = new HashMap<>(); // Stores differences for right part

        long initialCount = 0;
        long zero = 0;

        // Compute initial partition differences and store in `right`
        for (int i = 1; i < n; i++) {
            Long diff = prefix[i - 1] - suffix[i];
            right.put(diff, right.getOrDefault(diff, zero) + 1);
            if (diff == 0) {
                initialCount++;
            }
        }

        long maxCount = initialCount;
        long pivotCount;

        // Iterate through each index to simulate modifying nums[j]
        for (int j = 0; j < n; j++) {
            long diff = k - nums[j];

            if (j > 0) {
                long prevDiff = prefix[j - 1] - suffix[j];
                right.put(prevDiff, right.get(prevDiff) - 1);
                if (right.get(prevDiff) == 0) {
                    right.remove(prevDiff);
                }
                left.put(prevDiff, left.getOrDefault(prevDiff, zero) + 1);
            }

            pivotCount = right.getOrDefault(-diff, zero) + left.getOrDefault(diff, zero);
            maxCount = Math.max(maxCount, pivotCount);
        }

        return (int) maxCount;
    }
}
