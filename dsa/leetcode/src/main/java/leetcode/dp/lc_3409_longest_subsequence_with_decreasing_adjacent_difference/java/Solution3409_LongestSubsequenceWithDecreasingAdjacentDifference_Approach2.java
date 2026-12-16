package leetcode.dp.lc_3409_longest_subsequence_with_decreasing_adjacent_difference.java;

// Problem: Longest Subsequence With Decreasing Adjacent Difference
// Approach 2/3: Fastest JAVA solution. Beats 100% in TC and SC.
// Source: https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3409 - Longest Subsequence With Decreasing Adjacent Difference (Medium)
 *
 * You are given an array of integers nums.
 *
 * Your task is to find the length of the longest subsequence seq of nums, such that the absolute
 * differences between consecutive elements form a non-increasing sequence of integers. In other words, for
 * a subsequence seq_0, seq_1, seq_2, ..., seq_m of nums, |seq_1 - seq_0| >= |seq_2 - seq_1| >= ... >=
 * |seq_m - seq_m - 1|.
 *
 * Return the length of such a subsequence.
 *
 * Example 1:
 *
 * Input: nums = [16,6,3]
 *
 * Output: 3
 *
 * Explanation:
 *
 * The longest subsequence is [16, 6, 3] with the absolute adjacent differences [10, 3].
 *
 * Example 2:
 *
 * Input: nums = [6,5,3,4,2,1]
 *
 * Output: 4
 *
 * Explanation:
 *
 * The longest subsequence is [6, 4, 2, 1] with the absolute adjacent differences [2, 2, 1].
 *
 * Example 3:
 *
 * Input: nums = [10,20,10,19,10,20]
 *
 * Output: 5
 *
 * Explanation:
 *
 * The longest subsequence is [10, 20, 10, 19, 10] with the absolute adjacent differences [10, 10, 9, 9].
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 10^4
 *
 * - 1 <= nums[i] <= 300
 */
public class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2 {
    public int longestSubsequence(int[] nums) {
        int[][] dp=new int[301][301];
        int max=0;
        for(int i=0;i<=300;i++)dp[nums[0]][i]=1;
        for(int i=1;i<nums.length;i++){
            int g=nums[i];
            for(int j=0;j<=300;j++){
                int curr=0;
             if(g-j>0){
                curr=Math.max(dp[g-j][j]+1,curr);
             }
             if(g+j<=300){
               curr=Math.max(dp[g+j][j]+1,curr);
             }
             dp[g][j]=Math.max(curr,dp[g][j]);
            }
            for(int j=299;j>=0;j--){
               dp[g][j]=Math.max(dp[g][j],dp[g][j+1]);
               max=Math.max(max,dp[g][j]);
            }
            
        }
        return max;
        
    }

    
}
