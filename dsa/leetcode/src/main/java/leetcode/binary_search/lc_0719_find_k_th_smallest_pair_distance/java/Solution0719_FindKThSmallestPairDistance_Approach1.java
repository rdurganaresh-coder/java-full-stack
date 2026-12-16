package leetcode.binary_search.lc_0719_find_k_th_smallest_pair_distance.java;

// Problem: Find K-th Smallest Pair Distance
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/find-k-th-smallest-pair-distance/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #719 - Find K-th Smallest Pair Distance (Hard)
 *
 * The distance of a pair of integers a and b is defined as the absolute difference between a and b.
 *
 * Given an integer array nums and an integer k, return the k^th smallest distance among all the pairs
 * nums[i] and nums[j] where 0 <= i < j < nums.length.
 *
 * Example 1:
 *
 * Input: nums = [1,3,1], k = 1
 * Output: 0
 * Explanation: Here are all the pairs:
 * (1,3) -> 2
 * (1,1) -> 0
 * (3,1) -> 2
 * Then the 1^st smallest distance pair is (1,1), and its distance is 0.
 *
 * Example 2:
 *
 * Input: nums = [1,1,1], k = 2
 * Output: 0
 *
 * Example 3:
 *
 * Input: nums = [1,6,1], k = 3
 * Output: 5
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 2 <= n <= 10^4
 *
 * - 0 <= nums[i] <= 10^6
 *
 * - 1 <= k <= n * (n - 1) / 2
 */
public class Solution0719_FindKThSmallestPairDistance_Approach1 {

    public int smallestDistancePair(int[] nums, int k) {
        int arrayLength = nums.length;

        // Find the maximum element in the array
        int maxElement = Integer.MIN_VALUE;
        for (int num : nums) {
            maxElement = Math.max(maxElement, num);
        }

        // Initialize a bucket array to store counts of each distance
        int[] distanceBucket = new int[maxElement + 1];

        // Populate the bucket array with counts of each distance
        for (int i = 0; i < arrayLength; ++i) {
            for (int j = i + 1; j < arrayLength; ++j) {
                // Compute the distance between nums[i] and nums[j]
                int distance = Math.abs(nums[i] - nums[j]);

                // Increment the count for this distance in the bucket
                ++distanceBucket[distance];
            }
        }

        // Find the k-th smallest distance
        for (int dist = 0; dist <= maxElement; ++dist) {
            // Reduce k by the number of pairs with the current distance
            k -= distanceBucket[dist];

            // If k is less than or equal to 0, return the current distance
            if (k <= 0) {
                return dist;
            }
        }

        return -1; // Return -1 if no distance found, should not reach here
    }
}
