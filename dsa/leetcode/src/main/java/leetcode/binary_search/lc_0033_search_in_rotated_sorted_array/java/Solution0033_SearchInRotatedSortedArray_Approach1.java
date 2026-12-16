package leetcode.binary_search.lc_0033_search_in_rotated_sorted_array.java;

// Problem: Search in Rotated Sorted Array
// Approach 1/3:  Explained Super Simply Beats 100% Best Solution
// Source: https://leetcode.com/problems/search-in-rotated-sorted-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #33 - Search in Rotated Sorted Array (Medium)
 *
 * There is an integer array nums sorted in ascending order (with distinct values).
 *
 * Prior to being passed to your function, nums is possibly left rotated at an unknown index k (1 <= k <
 * nums.length) such that the resulting array is [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ...,
 * nums[k-1]] (0-indexed). For example, [0,1,2,4,5,6,7] might be left rotated by 3 indices and become
 * [4,5,6,7,0,1,2].
 *
 * Given the array nums after the possible rotation and an integer target, return the index of target if it
 * is in nums, or -1 if it is not in nums.
 *
 * You must write an algorithm with O(log n) runtime complexity.
 *
 * Example 1:
 *
 * Input: nums = [4,5,6,7,0,1,2], target = 0
 * Output: 4
 *
 * Example 2:
 *
 * Input: nums = [4,5,6,7,0,1,2], target = 3
 * Output: -1
 *
 * Example 3:
 *
 * Input: nums = [1], target = 0
 * Output: -1
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5000
 *
 * - -10^4 <= nums[i] <= 10^4
 *
 * - All values of nums are unique.
 *
 * - nums is an ascending array that is possibly rotated.
 *
 * - -10^4 <= target <= 10^4
 */
public class Solution0033_SearchInRotatedSortedArray_Approach1 {
    public int search(int[] nums, int target) {
        int start = 0, end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) return mid;

            // Check if left part is sorted
            if (nums[mid] >= nums[start]) {
                if (target >= nums[start] && target < nums[mid]) {
                    end = mid - 1; // move left
                } else {
                    start = mid + 1; // move right
                }
            } 
            // Right part is sorted
            else {
                if (target > nums[mid] && target <= nums[end]) {
                    start = mid + 1; // move right
                } else {
                    end = mid - 1; // move left
                }
            }
        }

        return -1;
    }
}
