package leetcode.dp.lc_1955_count_number_of_special_subsequences.java;

// Problem: Count Number of Special Subsequences
// Approach 1/2: Easiest Java Solution!!!
// Source: https://leetcode.com/problems/count-number-of-special-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1955 - Count Number of Special Subsequences (Hard)
 *
 * A sequence is special if it consists of a positive number of 0s, followed by a positive number of 1s,
 * then a positive number of 2s.
 *
 * - For example, [0,1,2] and [0,0,1,1,1,2] are special.
 *
 * - In contrast, [2,1,0], [1], and [0,1,2,0] are not special.
 *
 * Given an array nums (consisting of only integers 0, 1, and 2), return the number of different
 * subsequences that are special. Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * A subsequence of an array is a sequence that can be derived from the array by deleting some or no
 * elements without changing the order of the remaining elements. Two subsequences are different if the set
 * of indices chosen are different.
 *
 * Example 1:
 *
 * Input: nums = [0,1,2,2]
 * Output: 3
 * Explanation: The special subsequences are bolded [0,1,2,2], [0,1,2,2], and [0,1,2,2].
 *
 * Example 2:
 *
 * Input: nums = [2,2,0,0]
 * Output: 0
 * Explanation: There are no special subsequences in [2,2,0,0].
 *
 * Example 3:
 *
 * Input: nums = [0,1,2,0,1,2]
 * Output: 7
 * Explanation: The special subsequences are bolded:
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 * - [0,1,2,0,1,2]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 2
 */
public class Solution1955_CountNumberOfSpecialSubsequences_Approach1 {
    int mod = 1000000007;
    Integer dp[][];
    public int countSpecialSubsequences(int[] nums) {
        int n = nums.length;
        dp = new Integer[n][4];
        return recur(0,0,nums,n);
    }
    int recur(int idx,int val,int nums[],int n)
    {
        if(idx==n)
        {
            if(val == 3)return 1;
            return 0;
        }
        if(dp[idx][val]!=null)return dp[idx][val];
        int res = 0;
        int cur = nums[idx]+1;
        int diff = cur-val;
        if(diff == 0 || diff == 1)
        {
            res = (res + recur(idx+1,cur,nums,n))%mod;
        }
        res = (res + recur(idx+1,val,nums,n))%mod;
        return dp[idx][val]=res;
    }
}
