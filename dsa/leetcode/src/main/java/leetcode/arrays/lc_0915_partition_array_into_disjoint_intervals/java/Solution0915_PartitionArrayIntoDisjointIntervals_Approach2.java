package leetcode.arrays.lc_0915_partition_array_into_disjoint_intervals.java;

// Problem: Partition Array into Disjoint Intervals
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/partition-array-into-disjoint-intervals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #915 - Partition Array into Disjoint Intervals (Medium)
 *
 * Given an integer array nums, partition it into two (contiguous) subarrays left and right so that:
 *
 * - Every element in left is less than or equal to every element in right.
 *
 * - left and right are non-empty.
 *
 * - left has the smallest possible size.
 *
 * Return the length of left after such a partitioning.
 *
 * Test cases are generated such that partitioning exists.
 *
 * Example 1:
 *
 * Input: nums = [5,0,3,8,6]
 * Output: 3
 * Explanation: left = [5,0,3], right = [8,6]
 *
 * Example 2:
 *
 * Input: nums = [1,1,1,0,6,12]
 * Output: 4
 * Explanation: left = [1,1,1,0], right = [6,12]
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 10^6
 *
 * - There is at least one valid answer for the given input.
 */
public class Solution0915_PartitionArrayIntoDisjointIntervals_Approach2 {
    public int partitionDisjoint(int[] nums) {
        int N = nums.length;
        int[] minRight = new int[N];
        minRight[N - 1] = nums[N - 1];

        for (int i = N - 2; i >= 0; --i) {
            minRight[i] = Math.min(minRight[i + 1], nums[i]);
        }

        int currMax = nums[0];
        for (int i = 1; i < N; ++i) {
            currMax = Math.max(currMax, nums[i - 1]);
            if (currMax <= minRight[i]) {
                return i;
            }
        }
        // In case there is no solution, we'll return -1
        return -1;
    }
}
