package leetcode.binary_search.lc_0719_find_k_th_smallest_pair_distance.java;

// Problem: Find K-th Smallest Pair Distance
// Approach 3/3: Official Editorial #3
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
public class Solution0719_FindKThSmallestPairDistance_Approach3 {

    public int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        int arraySize = nums.length;

        // Initialize binary search range
        int low = 0;
        int high = nums[arraySize - 1] - nums[0];

        while (low < high) {
            int mid = (low + high) / 2;

            // Count pairs with distance <= mid
            int count = countPairsWithMaxDistance(nums, mid);

            // Adjust binary search bounds based on count
            if (count < k) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // Count number of pairs with distance <= maxDistance using a moving window
    private int countPairsWithMaxDistance(int[] nums, int maxDistance) {
        int count = 0;
        int arraySize = nums.length;
        int left = 0;

        for (int right = 0; right < arraySize; ++right) {
            // Adjust the left pointer to maintain the window with distances <=
            // maxDistance
            while (nums[right] - nums[left] > maxDistance) {
                ++left;
            }
            // Add the number of valid pairs ending at the current right index
            count += right - left;
        }
        return count;
    }
}
