package leetcode.dp.lc_0730_count_different_palindromic_subsequences.java;

// Problem: Count Different Palindromic Subsequences
// Approach 1/2: Beats 100%
// Source: https://leetcode.com/problems/count-different-palindromic-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #730 - Count Different Palindromic Subsequences (Hard)
 *
 * Given a string s, return the number of different non-empty palindromic subsequences in s. Since the
 * answer may be very large, return it modulo 10^9 + 7.
 *
 * A subsequence of a string is obtained by deleting zero or more characters from the string.
 *
 * A sequence is palindromic if it is equal to the sequence reversed.
 *
 * Two sequences a_1, a_2, ... and b_1, b_2, ... are different if there is some i for which a_i != b_i.
 *
 * Example 1:
 *
 * Input: s = "bccb"
 * Output: 6
 * Explanation: The 6 different non-empty palindromic subsequences are 'b', 'c', 'bb', 'cc', 'bcb', 'bccb'.
 * Note that 'bcb' is counted only once, even though it occurs twice.
 *
 * Example 2:
 *
 * Input: s = "abcdabcdabcdabcdabcdabcdabcdabcddcbadcbadcbadcbadcbadcbadcbadcba"
 * Output: 104860361
 * Explanation: There are 3104860382 different non-empty palindromic subsequences, which is 104860361 modulo
 * 10^9 + 7.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s[i] is either 'a', 'b', 'c', or 'd'.
 */
public class Solution0730_CountDifferentPalindromicSubsequences_Approach1 {
    public int countPalindromicSubsequences(String s) {
        int n = s.length();
        int[][] prefix = new int[n][4];//1-based
        Arrays.fill(prefix[0],-1);
        prefix[0][s.charAt(0)-'a'] = 0;
        for(int i=1;i<n;i++){
            int ch = s.charAt(i)-'a';
            for(int j=0;j<4;j++){
                if(j==ch){
                    prefix[i][j] = i;
                }else{
                    prefix[i][j] = prefix[i-1][j];
                }
            }
        }
        int[][] suffix = new int[n+1][4];//0-based
        Arrays.fill(suffix[n],n);
        for(int i=n-1;i>=0;i--){
            int ch = s.charAt(i)-'a';
            for(int j=0;j<4;j++){
                if(j==ch){
                    suffix[i][j] = i;
                }else{
                    suffix[i][j] = suffix[i+1][j];
                }
            }
        }
        Long[][] dp =new Long[n][n];
        return (int)memo(0,n-1,s,prefix,suffix,dp,n);
    }
    long mod = (long)1e9+7;
    public long memo(int i,int j,String s,int[][] pref,int[][] suff,Long[][] dp,int n){
        if(i>j) return 0;
        if(dp[i][j]!=null) return dp[i][j];
        long cnt = 0;
        for(int ch = 0;ch<4;ch++){
            int next = suff[i][ch];
            int prev = pref[j][ch];
            if(next<=j){
                cnt++;
            }
            if(next!=n && prev!=-1 && next<prev){
                cnt = (cnt+1+memo(next+1,prev-1,s,pref,suff,dp,n))%mod;
            }
        }
        return dp[i][j] = cnt;
    }
}
