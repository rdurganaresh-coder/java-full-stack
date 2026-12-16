package leetcode.dp.lc_1959_minimum_total_space_wasted_with_k_resizing_operations.java;

// Problem: Minimum Total Space Wasted With K Resizing Operations
// Approach 1/2: 🚀 Dynamic Programming | Java
// Source: https://leetcode.com/problems/minimum-total-space-wasted-with-k-resizing-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1959 - Minimum Total Space Wasted With K Resizing Operations (Medium)
 *
 * You are currently designing a dynamic array. You are given a 0-indexed integer array nums, where nums[i]
 * is the number of elements that will be in the array at time i. In addition, you are given an integer k,
 * the maximum number of times you can resize the array (to any size).
 *
 * The size of the array at time t, size_t, must be at least nums[t] because there needs to be enough space
 * in the array to hold all the elements. The space wasted at time t is defined as size_t - nums[t], and the
 * total space wasted is the sum of the space wasted across every time t where 0 <= t < nums.length.
 *
 * Return the minimum total space wasted if you can resize the array at most k times.
 *
 * Note: The array can have any size at the start and does not count towards the number of resizing operations.
 *
 * Example 1:
 *
 * Input: nums = [10,20], k = 0
 * Output: 10
 * Explanation: size = [20,20].
 * We can set the initial size to be 20.
 * The total wasted space is (20 - 10) + (20 - 20) = 10.
 *
 * Example 2:
 *
 * Input: nums = [10,20,30], k = 1
 * Output: 10
 * Explanation: size = [20,20,30].
 * We can set the initial size to be 20 and resize to 30 at time 2.
 * The total wasted space is (20 - 10) + (20 - 20) + (30 - 30) = 10.
 *
 * Example 3:
 *
 * Input: nums = [10,20,15,30,20], k = 2
 * Output: 15
 * Explanation: size = [10,20,20,30,30].
 * We can set the initial size to 10, resize to 20 at time 1, and resize to 30 at time 3.
 * The total wasted space is (10 - 10) + (20 - 20) + (20 - 15) + (30 - 30) + (30 - 20) = 15.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 200
 *
 * - 1 <= nums[i] <= 10^6
 *
 * - 0 <= k <= nums.length - 1
 */
public class Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1 {
    public int INF = Integer.MAX_VALUE;
	
	public int minSpaceWastedKResizing(int[] nums, int k) {
		int[][] dp = new int[nums.length+1][k+1];
        for(int i=0;i<nums.length;i++) Arrays.fill(dp[i],-1);
        
        for(int i=0;i<=k;i++)dp[nums.length][i]=0;

        for(int idx=nums.length-1;idx>=0;idx--){
            for(int kLeft=0;kLeft<=k;kLeft++){
            
                int maxValue = nums[idx];
                int cummulativeSum = 0;
                int minCost= Integer.MAX_VALUE;
                for(int i=idx;i<nums.length;i++){
                    
                    cummulativeSum+=nums[i];maxValue= Math.max(maxValue,nums[i]);
                    
                    //split at currIdx
                    int remainingArrayCost = INF;
                    if(kLeft-1>=0)
                        remainingArrayCost = dp[i+1][kLeft-1];
                    
                    int splitCost = remainingArrayCost==INF?INF:(i-idx+1)*maxValue - cummulativeSum + remainingArrayCost;
                    minCost = Math.min(minCost,splitCost);
                    
                    // consider the whole segment
                    if(i==nums.length-1){
                        minCost = Math.min(minCost,(i-idx+1)*maxValue - cummulativeSum);
                    }
                    
                }
                dp[idx][kLeft]=minCost;
            }
        }
        return dp[0][k];
    }
}
