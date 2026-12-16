package leetcode.binary_search.lc_0035_search_insert_position.java;

// Problem: Search Insert Position
// Approach 3/3: 🚀 Best Optimal Solution | O(log n) | Beats 100% | Java | C++ | Python | JavaScript
// Source: https://leetcode.com/problems/search-insert-position/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #35 - Search Insert Position (Easy)
 *
 * Given a sorted array of distinct integers and a target value, return the index if the target is found. If
 * not, return the index where it would be if it were inserted in order.
 *
 * You must write an algorithm with O(log n) runtime complexity.
 *
 * Example 1:
 *
 * Input: nums = [1,3,5,6], target = 5
 * Output: 2
 *
 * Example 2:
 *
 * Input: nums = [1,3,5,6], target = 2
 * Output: 1
 *
 * Example 3:
 *
 * Input: nums = [1,3,5,6], target = 7
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - -10^4 <= nums[i] <= 10^4
 *
 * - nums contains distinct values sorted in ascending order.
 *
 * - -10^4 <= target <= 10^4
 */
public class Solution0035_SearchInsertPosition_Approach3 {
    public int searchInsert(int[] nums, int target) {

        int start = 0;
        int end = nums.length - 1;
        int mid = 0;

        while (start <= end) {

            mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            else if (nums[mid] < target) {
                start = mid + 1;
            }

            else {
                end = mid - 1;
            }
        }

        return (target > nums[mid]) ? mid + 1 : mid;
    }
}
