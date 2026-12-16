package leetcode.dp.lc_1278_palindrome_partitioning_iii.java;

// Problem: Palindrome Partitioning III
// Approach 2/2: Palindrome Partitioning III using Recursion + Memoization (Top-Down DP)
// Source: https://leetcode.com/problems/palindrome-partitioning-iii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1278 - Palindrome Partitioning III (Hard)
 *
 * You are given a string s containing lowercase letters and an integer k. You need to :
 *
 * - First, change some characters of s to other lowercase English letters.
 *
 * - Then divide s into k non-empty disjoint substrings such that each substring is a palindrome.
 *
 * Return the minimal number of characters that you need to change to divide the string.
 *
 * Example 1:
 *
 * Input: s = "abc", k = 2
 * Output: 1
 * Explanation: You can split the string into "ab" and "c", and change 1 character in "ab" to make it palindrome.
 *
 * Example 2:
 *
 * Input: s = "aabbc", k = 3
 * Output: 0
 * Explanation: You can split the string into "aa", "bb" and "c", all of them are palindrome.
 *
 * Example 3:
 *
 * Input: s = "leetcode", k = 8
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= k <= s.length <= 100.
 *
 * - s only contains lowercase English letters.
 */
public class Solution1278_PalindromePartitioningIii_Approach2 {
    private int subCost(String s,int i,int j,int[][]dp, int[][]pal){
        if(i>=j){
            return 0;
        }
        if(pal[i][j]!=-1){
            return pal[i][j];
        }
        if(s.charAt(i)==s.charAt(j)){
             pal[i][j]=subCost(s,i+1,j-1,dp,pal);
        }
        else{
             pal[i][j]=1+subCost(s,i+1,j-1,dp,pal);
        }
        return pal[i][j];
    }

    private int f(String s,int idx,int k, int[][]dp, int[][]pal){
        int n=s.length();

        if(n-idx < k){
            return Integer.MAX_VALUE;
        }
        if(k==1){
            return subCost(s,idx,n-1,dp,pal);
        }
        if(dp[idx][k]!=-1){
            return dp[idx][k];
        }

        int ans=Integer.MAX_VALUE;
        for(int i=idx;i<=n-k;i++){
            int curr=subCost(s,idx,i,dp,pal);
            int next=f(s,i+1,k-1,dp,pal);
            if(next!=Integer.MAX_VALUE){
                ans=Math.min(ans,curr+next);
            }
        }
        return dp[idx][k]=ans;
    }

    public int palindromePartition(String s, int k) {
        int n=s.length();

        int[][] pal=new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(pal[i],-1);
        }

        int[][] dp=new int[n][k+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        return f(s,0,k,dp,pal);
    }
}
