package leetcode.dp.lc_1671_minimum_number_of_removals_to_make_mountain_array.java;

// Problem: Minimum Number of Removals to Make Mountain Array
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-number-of-removals-to-make-mountain-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1671 - Minimum Number of Removals to Make Mountain Array (Hard)
 *
 * You may recall that an array arr is a mountain array if and only if:
 *
 * - arr.length >= 3
 *
 * - There exists some index i (0-indexed) with 0 < i < arr.length - 1 such that:
 *
 * - arr[0] < arr[1] < ... < arr[i - 1] < arr[i]
 *
 * - arr[i] > arr[i + 1] > ... > arr[arr.length - 1]
 *
 * Given an integer array nums, return the minimum number of elements to remove to make nums a mountain array.
 *
 * Example 1:
 *
 * Input: nums = [1,3,1]
 * Output: 0
 * Explanation: The array itself is a mountain array so we do not need to remove any elements.
 *
 * Example 2:
 *
 * Input: nums = [2,1,1,5,6,2,3,1]
 * Output: 3
 * Explanation: One solution is to remove the elements at indices 0, 1, and 5, making the array nums =
 * [1,5,6,3,1].
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - It is guaranteed that you can make a mountain array out of nums.
 */
public class Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1 {

    public int minimumMountainRemovals(int[] nums) {
        int N = nums.length;

        int[] lisLength = new int[N];
        int[] ldsLength = new int[N];

        Arrays.fill(lisLength, 1);
        Arrays.fill(ldsLength, 1);

        // Stores the length of longest increasing subsequence that ends at i.
        for (int i = 0; i < N; i++) {
            for (int j = i - 1; j >= 0; j--) {
                if (nums[i] > nums[j]) {
                    lisLength[i] = Math.max(lisLength[i], lisLength[j] + 1);
                }
            }
        }

        // Stores the length of longest decreasing subsequence that starts at i.
        for (int i = N - 1; i >= 0; i--) {
            for (int j = i + 1; j < N; j++) {
                if (nums[i] > nums[j]) {
                    ldsLength[i] = Math.max(ldsLength[i], ldsLength[j] + 1);
                }
            }
        }

        int minRemovals = Integer.MAX_VALUE;
        for (int i = 0; i < N; i++) {
            if (lisLength[i] > 1 && ldsLength[i] > 1) {
                minRemovals = Math.min(
                    minRemovals,
                    N - lisLength[i] - ldsLength[i] + 1
                );
            }
        }

        return minRemovals;
    }
}
