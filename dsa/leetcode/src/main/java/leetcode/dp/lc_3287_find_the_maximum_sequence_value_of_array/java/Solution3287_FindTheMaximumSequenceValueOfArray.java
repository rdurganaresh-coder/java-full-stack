package leetcode.dp.lc_3287_find_the_maximum_sequence_value_of_array.java;

// Problem: Find the Maximum Sequence Value of Array
// Approach 1/1: Easiest brute force solution !!!
// Source: https://leetcode.com/problems/find-the-maximum-sequence-value-of-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3287 - Find the Maximum Sequence Value of Array (Hard)
 *
 * You are given an integer array nums and a positive integer k.
 *
 * The value of a sequence seq of size 2 * x is defined as:
 *
 * - (seq[0] OR seq[1] OR ... OR seq[x - 1]) XOR (seq[x] OR seq[x + 1] OR ... OR seq[2 * x - 1]).
 *
 * Return the maximum value of any subsequence of nums having size 2 * k.
 *
 * Example 1:
 *
 * Input: nums = [2,6,7], k = 1
 *
 * Output: 5
 *
 * Explanation:
 *
 * The subsequence [2, 7] has the maximum value of 2 XOR 7 = 5.
 *
 * Example 2:
 *
 * Input: nums = [4,2,5,6,7], k = 2
 *
 * Output: 2
 *
 * Explanation:
 *
 * The subsequence [4, 5, 6, 7] has the maximum value of (4 OR 5) XOR (6 OR 7) = 2.
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 400
 *
 * - 1 <= nums[i] < 2^7
 *
 * - 1 <= k <= nums.length / 2
 */
public class Solution3287_FindTheMaximumSequenceValueOfArray {
    public int maxValue(int[] nums, int k) {
            int n = nums.length;
            int[] revnums = new int[n];
            int p1 = n-1;
            for(int i=0;i<n;i++) {
                revnums[p1] = nums[i];
                p1--;
            }
            int ma = (int)Math.pow(2,7);
            int[][][] dp = new int[n+1][k+1][ma],
                      dp1 = new int[n+1][k+1][ma];
            dp[0][0][0] = 1;
            for(int i=1;i<n+1;i++){
                for(int j = 0;j<k+1;j++){
                    if(j==0) {
                        dp[i][j][0]=1;continue;
                    }
                    for(int l = 0 ;l < ma ; l++){
                        if(dp[i-1][j-1][l]==1) {
                            dp[i][j][l | nums[i-1]]=1;
                            // System.out.println
                        }
                        if(dp[i-1][j][l] == 1)
                            dp[i][j][l]=1;
                    }
                }
            }
            dp1[0][0][0] = 1;
            for(int i=1;i<n+1;i++){
                for(int j = 0;j<k+1;j++){
                    if(j==0) {
                        dp1[i][j][0]=1;continue;
                    }
                    for(int l = 0 ;l < ma ; l++){
                        if(dp1[i-1][j-1][l]==1) {
                            dp1[i][j][l | revnums[i-1]]=1;
                        }
                        if(dp1[i-1][j][l] == 1)
                            dp1[i][j][l]=1;
                    }
                }
            }
            int ans = 0 ;
            for(int i=0;i<n-k;i++){
                for(int j=0;j<ma;j++){
                    for(int l=0;l<ma;l++){
                        if(dp[i+1][k][j] == 1 && 
                            dp1[n-i-1][k][l] == 1
                        ){
                            ans = Math.max(ans,j ^ l);
                        }
                        
                    }
                }
            }
            return ans;

        }
    }
