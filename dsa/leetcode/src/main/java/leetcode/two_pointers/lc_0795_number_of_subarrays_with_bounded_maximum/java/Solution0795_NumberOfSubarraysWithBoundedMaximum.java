package leetcode.two_pointers.lc_0795_number_of_subarrays_with_bounded_maximum.java;

// Problem: Number of Subarrays with Bounded Maximum
// Approach 1/1: EASY JAVA SOLUTION IN O(N) TIME COMPLEXITY.
// Source: https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #795 - Number of Subarrays with Bounded Maximum (Medium)
 *
 * Given an integer array nums and two integers left and right, return the number of contiguous non-empty
 * subarrays such that the value of the maximum array element in that subarray is in the range [left,
 * right].
 *
 * The test cases are generated so that the answer will fit in a 32-bit integer.
 *
 * Example 1:
 *
 * Input: nums = [2,1,4,3], left = 2, right = 3
 * Output: 3
 * Explanation: There are three subarrays that meet the requirements: [2], [2, 1], [3].
 *
 * Example 2:
 *
 * Input: nums = [2,9,2,5,6], left = 2, right = 8
 * Output: 7
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 10^9
 *
 * - 0 <= left <= right <= 10^9
 */
public class Solution0795_NumberOfSubarraysWithBoundedMaximum {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
       int ind = 0;
       int start = 0, end = 0, count = 0;
       while(end < nums.length){
        if(nums[end] > right){
            end = end+1;
            start = end;
            ind = end;
        }else{
            if(nums[end] >= left){
                ind = end;
            }
            if(nums[ind] >= left)
            count += ind-start+1;
            end++;
        }
       }
       return count; 
    }
}
