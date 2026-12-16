package leetcode.stacks_queues.lc_1574_shortest_subarray_to_be_removed_to_make_array_sorted.java;

// Problem: Shortest Subarray to be Removed to Make Array Sorted
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/shortest-subarray-to-be-removed-to-make-array-sorted/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1574 - Shortest Subarray to be Removed to Make Array Sorted (Medium)
 *
 * Given an integer array arr, remove a subarray (can be empty) from arr such that the remaining elements in
 * arr are non-decreasing.
 *
 * Return the length of the shortest subarray to remove.
 *
 * A subarray is a contiguous subsequence of the array.
 *
 * Example 1:
 *
 * Input: arr = [1,2,3,10,4,2,3,5]
 * Output: 3
 * Explanation: The shortest subarray we can remove is [10,4,2] of length 3. The remaining elements after
 * that will be [1,2,3,3,5] which are sorted.
 * Another correct solution is to remove the subarray [3,10,4].
 *
 * Example 2:
 *
 * Input: arr = [5,4,3,2,1]
 * Output: 4
 * Explanation: Since the array is strictly decreasing, we can only keep a single element. Therefore we need
 * to remove a subarray of length 4, either [5,4,3,2] or [4,3,2,1].
 *
 * Example 3:
 *
 * Input: arr = [1,2,3]
 * Output: 0
 * Explanation: The array is already non-decreasing. We do not need to remove any elements.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^5
 *
 * - 0 <= arr[i] <= 10^9
 */
public class Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1 {

    private int helperBinarySearch(int[] arr, int left, int right, int target) {
        // Find the first index where arr[mid] >= target
        // finding lowerbound
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] >= target) right = mid;
            else left = mid + 1;
        }
        return left;
    }

    public int findLengthOfShortestSubarray(int[] arr) {
        int n = arr.length;
        int left = 0, right = n - 1;

        // Find the longest non-decreasing subarray from the left
        while (left + 1 < n && arr[left] <= arr[left + 1]) left++;

        // Find the longest non-decreasing subarray from the right
        while (right - 1 >= 0 && arr[right] >= arr[right - 1]) right--;

        // If the entire array is already sorted
        if (left >= right) return 0;

        // Start with removing either left or right part completely
        int ans = Math.min(n - (left + 1), right);

        // Try to merge the left and right parts
        for (int i = 0; i <= left; i++) {
            int target = arr[i];
            int j = helperBinarySearch(arr, right, n, target);
            ans = Math.min(ans, j - (i + 1));
        }

        return ans;
    }
}
