package leetcode.arrays.lc_1144_decrease_elements_to_make_array_zigzag.java;

// Problem: Decrease Elements To Make Array Zigzag
// Approach 1/1: 100% efficient solution
// Source: https://leetcode.com/problems/decrease-elements-to-make-array-zigzag/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1144 - Decrease Elements To Make Array Zigzag (Medium)
 *
 * Given an array nums of integers, a move consists of choosing any element and decreasing it by 1.
 *
 * An array A is a zigzag array if either:
 *
 * - Every even-indexed element is greater than adjacent elements, ie. A[0] > A[1] < A[2] > A[3] < A[4] > ...
 *
 * - OR, every odd-indexed element is greater than adjacent elements, ie. A[0] < A[1] > A[2] < A[3] > A[4] < ...
 *
 * Return the minimum number of moves to transform the given array nums into a zigzag array.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3]
 * Output: 2
 * Explanation: We can decrease 2 to 0 or 3 to 1.
 *
 * Example 2:
 *
 * Input: nums = [9,6,1,6,2]
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 1000
 */
public class Solution1144_DecreaseElementsToMakeArrayZigzag {
    public int movesToMakeZigzag(int[] nums) {
       int odd = 0, even =0;
       int n = nums.length ;

       for(int i=0 ; i< n ; i++){
        if((i-1>=0 && nums[i-1]<= nums[i]) || (i+1<n && nums[i+1]<= nums[i])){
            int min = Integer.MAX_VALUE ;

            if(i-1>=0){
                min = Math.min(min, nums[i-1]);
            }
            if(i+1<n){
            min = Math.min(min , nums[i+1]);
            }
           int cost = nums[i]-min+1;
            if(i %2 == 0){
                even += cost;
            }else{
                odd += cost;
            }
        }
       }

       return Math.min(even, odd); 
    }
}
