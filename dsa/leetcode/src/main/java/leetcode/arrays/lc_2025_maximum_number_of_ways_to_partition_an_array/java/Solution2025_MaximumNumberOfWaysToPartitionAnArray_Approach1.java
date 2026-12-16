package leetcode.arrays.lc_2025_maximum_number_of_ways_to_partition_an_array.java;

// Problem: Maximum Number of Ways to Partition an Array
// Approach 1/2: Prefix Sums with Indexed Pivot Lookup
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
public class Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach1 {

    public int waysToPartition(int[] nums, int k) {
        int n = nums.length;

        /*
         * prefixToPivots[sum] contains all pivots having
         * the given left-side sum.
         *
         * For pivot p:
         * left side = nums[0 ... p - 1]
         */
        Map<Long, List<Integer>> prefixToPivots = new HashMap<>();

        long prefixSum = 0;

        for (int pivot = 1; pivot < n; pivot++) {
            prefixSum += nums[pivot - 1];

            prefixToPivots
                    .computeIfAbsent(prefixSum, x -> new ArrayList<>())
                    .add(pivot);
        }
        long totalSum = prefixSum + nums[n - 1];
        int maxWays = 0;

        // Case 1: Do not change any element.
        if ((totalSum &1) == 0) {
            List<Integer> pivots = prefixToPivots.get(totalSum >>1);
            if (pivots != null) {
                maxWays = pivots.size();
            }
        }

        // Case 2: Change nums[j] to k.
        for (int j = 0; j < n; j++) {
            long difference = (long) k - nums[j];
            long newTotalSum = totalSum + difference;

            if ((newTotalSum&1) != 0) {
                continue;
            }

            long newTarget = (newTotalSum >>1);
            int ways = 0;

            /*
             * For pivot <= j, the original prefix sum remains unchanged.
             */
            var leftPivots = prefixToPivots.get(newTarget);
          
            /*
             * For pivot > j, originalPrefix + difference = newTarget
             * Therefore: Look for originalPrefix = newTarget - difference
             */
            var rightPivots = prefixToPivots.get(newTarget - difference);
            if (leftPivots != null)
                ways += countLessThanOrEqual(leftPivots, j);
            if (rightPivots != null)
                ways += rightPivots.size() - countLessThanOrEqual(rightPivots, j);

            maxWays = Math.max(maxWays, ways);
        }

        return maxWays;
    }

    /*
     * Returns the number of values <= target.
     *
     * Since pivot indices were inserted in increasing order,
     * each list is already sorted.
     */
    private int countLessThanOrEqual(List<Integer> indices, int target) {
        int left = 0;
        int right = indices.size();
        while (left < right) {
            int mid = ((left + right) >>1);
            if (indices.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
