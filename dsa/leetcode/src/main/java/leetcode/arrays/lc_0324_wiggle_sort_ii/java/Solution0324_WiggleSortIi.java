package leetcode.arrays.lc_0324_wiggle_sort_ii.java;

// Problem: Wiggle Sort II
// Approach 1/1: 🔥Simple and Beginner Friendly Solution | Best | Dry Run | Line by line Explanation | Brute Force
// Source: https://leetcode.com/problems/wiggle-sort-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #324 - Wiggle Sort II (Medium)
 *
 * Given an integer array nums, reorder it such that nums[0] < nums[1] > nums[2] < nums[3]....
 *
 * You may assume the input array always has a valid answer.
 *
 * Example 1:
 *
 * Input: nums = [1,5,1,1,6,4]
 * Output: [1,6,1,5,1,4]
 * Explanation: [1,4,1,5,1,6] is also accepted.
 *
 * Example 2:
 *
 * Input: nums = [1,3,2,2,3,1]
 * Output: [2,3,1,3,1,2]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5 * 10^4
 *
 * - 0 <= nums[i] <= 5000
 *
 * - It is guaranteed that there will be an answer for the given input nums.
 *
 * Follow Up: Can you do it in O(n) time and/or in-place with O(1) extra space?
 */
public class Solution0324_WiggleSortIi {
    public void wiggleSort(int[] nums) {
        int n = nums.length-1;
        int[] arr = Arrays.copyOf(nums,nums.length);
        Arrays.sort(arr);
        for(int i=1;i<nums.length;i+=2){
            nums[i]=arr[n--];
        }
        for(int i=0;i<nums.length;i+=2){
            nums[i]=arr[n--];
        }

    }
}
