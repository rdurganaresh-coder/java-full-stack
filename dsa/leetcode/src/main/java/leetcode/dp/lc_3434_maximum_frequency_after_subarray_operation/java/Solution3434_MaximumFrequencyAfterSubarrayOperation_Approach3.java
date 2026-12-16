package leetcode.dp.lc_3434_maximum_frequency_after_subarray_operation.java;

// Problem: Maximum Frequency After Subarray Operation
// Approach 3/3: easy to understand
// Source: https://leetcode.com/problems/maximum-frequency-after-subarray-operation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3434 - Maximum Frequency After Subarray Operation (Medium)
 *
 * You are given an array nums of length n. You are also given an integer k.
 *
 * You perform the following operation on nums once:
 *
 * - Select a subarray nums[i..j] where 0 <= i <= j <= n - 1.
 *
 * - Select an integer x and add x to all the elements in nums[i..j].
 *
 * Find the maximum frequency of the value k after the operation.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5,6], k = 1
 *
 * Output: 2
 *
 * Explanation:
 *
 * After adding -5 to nums[2..5], 1 has a frequency of 2 in [1, 2, -2, -1, 0, 1].
 *
 * Example 2:
 *
 * Input: nums = [10,2,3,4,5,5,4,3,2,2], k = 10
 *
 * Output: 4
 *
 * Explanation:
 *
 * After adding 8 to nums[1..9], 10 has a frequency of 4 in [10, 10, 11, 12, 13, 13, 12, 11, 10, 10].
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 50
 *
 * - 1 <= k <= 50
 */
public class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3 {
    public int maxFrequency(int[] nums, int k) {
       
        int[][] frq = new int[50][];// inner array: 0 -> counter(increment), 
        //1 -> count of K, 2 -> frq Of value - CntK(index[1]), reset array if 2 index value goes negative;
        
        int cntK = 0, max = 1;

       
        for(int i = 0; i < nums.length; i++){

            if(nums[i] == k){cntK++;continue;}

            int[] curr = frq[nums[i] - 1];

            if(curr == null || curr[0] == -100 || (curr != null && (curr[0] - (cntK - curr[1]) <= 0))) {
                
                frq[nums[i] - 1] = new int[]{1, cntK, 1};//frq, cntK, difference

            }else{

                curr[0]++;curr[2] = curr[0] - (cntK - curr[1]);

                if( curr[2] > max ){

                    max = curr[2];
                }
                
                if(curr[2] <= 0){curr[0] = -100;}//-100 -> reset(if count of k is more)

            }

       }
       return (max + cntK > nums.length) ? nums.length : max + cntK;
    }
}
