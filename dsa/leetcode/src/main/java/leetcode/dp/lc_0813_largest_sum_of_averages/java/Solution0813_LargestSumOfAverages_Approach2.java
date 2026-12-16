package leetcode.dp.lc_0813_largest_sum_of_averages.java;

// Problem: Largest Sum of Averages
// Approach 2/3: EASIEST SOLUTION FOR THIS PROBLEM!!!(SIMPLE MEMOIZATION)
// Source: https://leetcode.com/problems/largest-sum-of-averages/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #813 - Largest Sum of Averages (Medium)
 *
 * You are given an integer array nums and an integer k. You can partition the array into at most k non-
 * empty adjacent subarrays. The score of a partition is the sum of the averages of each subarray.
 *
 * Note that the partition must use every integer in nums, and that the score is not necessarily an integer.
 *
 * Return the maximum score you can achieve of all the possible partitions. Answers within 10^-6 of the
 * actual answer will be accepted.
 *
 * Example 1:
 *
 * Input: nums = [9,1,2,3,9], k = 3
 * Output: 20.00000
 * Explanation:
 * The best choice is to partition nums into [9], [1, 2, 3], [9]. The answer is 9 + (1 + 2 + 3) / 3 + 9 = 20.
 * We could have also partitioned nums into [9, 1], [2], [3, 9], for example.
 * That partition would lead to a score of 5 + 2 + 6 = 13, which is worse.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4,5,6,7], k = 4
 * Output: 20.50000
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 10^4
 *
 * - 1 <= k <= nums.length
 */
public class Solution0813_LargestSumOfAverages_Approach2 {
    public double largestSumOfAverages(int[] nums, int k) {
        int n = nums.length;
        double dp[][]=new double[n][k+1];
        for(int i=0;i<n;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        return recur(nums,0,k,dp);
    }
    static double recur(int nums[],int idx,int k,double dp[][])
    {
        int n = nums.length;
        if(idx==n)return 0;
        if(dp[idx][k]!=-1)return dp[idx][k];
        if(k==1)
        {
            double sum=0;
            for(int i=idx;i<n;i++)
            {
                sum+=nums[i];
            }
            return dp[idx][k]=sum/(n-idx);
        }
        double ans = 0.0;
        double sum = 0.0;
            for(int j=idx;j<=n-k;j++)
            {
                sum+=nums[j];
                double avg = sum/(j-idx+1);
                ans = Math.max(ans,avg+recur(nums,j+1,k-1,dp));
            }
        return dp[idx][k]=ans;
    }
}
