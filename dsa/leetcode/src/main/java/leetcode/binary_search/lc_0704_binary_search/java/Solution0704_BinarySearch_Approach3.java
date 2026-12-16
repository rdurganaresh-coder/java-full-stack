package leetcode.binary_search.lc_0704_binary_search.java;

// Problem: Binary Search
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/binary-search/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #704 - Binary Search (Easy)
 *
 * Given an array of integers nums which is sorted in ascending order, and an integer target, write a
 * function to search target in nums. If target exists, then return its index. Otherwise, return -1.
 *
 * You must write an algorithm with O(log n) runtime complexity.
 *
 * Example 1:
 *
 * Input: nums = [-1,0,3,5,9,12], target = 9
 * Output: 4
 * Explanation: 9 exists in nums and its index is 4
 *
 * Example 2:
 *
 * Input: nums = [-1,0,3,5,9,12], target = 2
 * Output: -1
 * Explanation: 2 does not exist in nums so return -1
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - -10^4 < nums[i], target < 10^4
 *
 * - All the integers in nums are unique.
 *
 * - nums is sorted in ascending order.
 */
public class Solution0704_BinarySearch_Approach3 {
    public int search(int[] nums, int target) {
        // Set the left and right boundaries
        int left = 0, right = nums.length;
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        if (left < nums.length && nums[left] == target) {
            return left;
        } else {
            return -1;
        } 
    }
}
