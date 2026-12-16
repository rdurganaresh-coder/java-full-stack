package leetcode.binary_search.lc_0719_find_k_th_smallest_pair_distance.java;

// Problem: Find K-th Smallest Pair Distance
// Approach 2/3: Official Editorial #2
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
public class Solution0719_FindKThSmallestPairDistance_Approach2 {

    public int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        int arraySize = nums.length;
        int maxElement = nums[arraySize - 1];

        // Number of computed prefixes
        int prefixCountSize = maxElement + 1;

        // Initialize prefix counts and value counts
        int[] prefixCount = new int[prefixCountSize];
        int[] valueCount = new int[prefixCountSize];

        // Compute prefix counts and value counts
        int prefixIndex = 0;
        for (int value = 0; value < prefixCountSize; ++value) {
            while (prefixIndex < arraySize && nums[prefixIndex] <= value) {
                ++prefixIndex;
            }
            prefixCount[value] = prefixIndex;
        }
        for (int i = 0; i < arraySize; ++i) {
            ++valueCount[nums[i]];
        }

        // Binary search to find kth smallest distance
        int left = 0;
        int right = maxElement;
        while (left < right) {
            int middle = (left + right) / 2;

            // Compute number of pairs with distance <= middle
            int count = countPairs(nums, prefixCount, valueCount, middle);

            // Adjust bounds for binary search
            if (count < k) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }
        return left;
    }

    private int countPairs(
        int[] nums,
        int[] prefixCount,
        int[] valueCount,
        int maxDistance
    ) {
        int count = 0;
        int arraySize = nums.length;
        int index = 0;
        while (index < arraySize) {
            int currentValue = nums[index];
            int valueCountForCurrent = valueCount[currentValue];
            int pairsWithLargerValues =
                prefixCount[Math.min(
                        currentValue + maxDistance,
                        prefixCount.length - 1
                    )] -
                prefixCount[currentValue];
            int pairsWithSameValues =
                (valueCountForCurrent * (valueCountForCurrent - 1)) / 2;
            count +=
            pairsWithLargerValues * valueCountForCurrent + pairsWithSameValues;
            while (index + 1 < arraySize && nums[index] == nums[index + 1]) {
                ++index;
            }
            ++index;
        }
        return count;
    }
}
