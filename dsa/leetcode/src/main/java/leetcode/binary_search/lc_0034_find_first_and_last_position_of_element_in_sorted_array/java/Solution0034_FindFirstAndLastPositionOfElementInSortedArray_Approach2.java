package leetcode.binary_search.lc_0034_find_first_and_last_position_of_element_in_sorted_array.java;

// Problem: Find First and Last Position of Element in Sorted Array
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #34 - Find First and Last Position of Element in Sorted Array (Medium)
 *
 * Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of
 * a given target value.
 *
 * If target is not found in the array, return [-1, -1].
 *
 * You must write an algorithm with O(log n) runtime complexity.
 *
 * Example 1:
 *
 * Input: nums = [5,7,7,8,8,10], target = 8
 * Output: [3,4]
 *
 * Example 2:
 *
 * Input: nums = [5,7,7,8,8,10], target = 6
 * Output: [-1,-1]
 *
 * Example 3:
 *
 * Input: nums = [], target = 0
 * Output: [-1,-1]
 *
 * Constraints:
 *
 * - 0 <= nums.length <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 *
 * - nums is a non-decreasing array.
 *
 * - -10^9 <= target <= 10^9
 */
public class Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2 {
    public int[] searchRange(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        int[] result = {-1, -1};

        while (left <= right) {
            int mid = left  + ((right - left) / 2);

            if (nums[mid] == target) {
                result = findEdges(mid, nums, target);
                break;
            }

            else if (target < nums[mid]) {
                right = mid - 1;
            }

            else if (target > nums[mid]) {
                left = mid + 1;
            }
        }

        return result;
    }

    public int[] findEdges(int mid, int[] nums, int target) {
        int left = mid;
        int right = mid;
        int[] result = {left, right};

        while (left >= 0 && nums[left] == target) {
            result[0] = left;
            left --;
        }

        while (right <= nums.length - 1 && nums[right] == target) {
            result[1] = right;
            right ++;
        }

        return result;
    }
}
