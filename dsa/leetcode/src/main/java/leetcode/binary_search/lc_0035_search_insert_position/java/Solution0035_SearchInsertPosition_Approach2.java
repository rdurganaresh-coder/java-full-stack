package leetcode.binary_search.lc_0035_search_insert_position.java;

// Problem: Search Insert Position
// Approach 2/3: Time: 100% Space: 97.87% Search Insert Position in a Sorted Array (Linear Search Approach)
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
public class Solution0035_SearchInsertPosition_Approach2 {
    public int searchInsert(int[] nums, int target) {
        int size = nums.length;
        for (int i = 0 ; i < size ; i++){
            if(nums[i]==target){
                return i;
            }
        }
        int q=size-1;
        while(q>=0){
            if(target==0 && nums[0]>0){
                return 0;

            }
            if(nums[q]<target){
                return q+1;
            }
            else if(nums[0]>target){
                return 0;
            }
            q--;
            
        }
        
        if (size == 1 && target>nums[0]){
            return 1;
        }
        else if (size == 1 && target<nums[0]){
            return 0;
        }
        return -1;
    }
}
