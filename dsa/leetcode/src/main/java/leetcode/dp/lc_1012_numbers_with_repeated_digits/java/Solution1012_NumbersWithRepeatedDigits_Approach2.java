package leetcode.dp.lc_1012_numbers_with_repeated_digits.java;

// Problem: Numbers With Repeated Digits
// Approach 2/2: Digit DP + Bitmask Solution
// Source: https://leetcode.com/problems/numbers-with-repeated-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1012 - Numbers With Repeated Digits (Hard)
 *
 * Given an integer n, return the number of positive integers in the range [1, n] that have at least one
 * repeated digit.
 *
 * Example 1:
 *
 * Input: n = 20
 * Output: 1
 * Explanation: The only positive number (<= 20) with at least 1 repeated digit is 11.
 *
 * Example 2:
 *
 * Input: n = 100
 * Output: 10
 * Explanation: The positive numbers (<= 100) with atleast 1 repeated digit are 11, 22, 33, 44, 55, 66, 77,
 * 88, 99, and 100.
 *
 * Example 3:
 *
 * Input: n = 1000
 * Output: 262
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 */
public class Solution1012_NumbersWithRepeatedDigits_Approach2 {
    public int f(int idx,String s,boolean tight,int mask,int[][][]dp){
        int n=s.length();
        if(idx==n){
            return 1;
        }
        if(dp[idx][tight ? 1 : 0][mask]!=-1)
            return dp[idx][tight ? 1 : 0][mask];

        int maxi= (tight==true ? s.charAt(idx)-'0' : 9);
        int ans=0;

        for(int i=0;i<=maxi;i++){
            if(mask==0 && i==0){
                boolean new_tight = (tight && i==maxi);
                ans+=f(idx+1,s,new_tight,0,dp);
            }
            else{
                if((mask & (1<<i))==0){
                    boolean new_tight=false; 
                    if(tight==true && i==maxi)new_tight=true;
                    int new_mask = mask | (1<<i);
                    ans+=f(idx+1,s,new_tight,new_mask,dp);
                }
            }
        }

        dp[idx][tight ? 1 : 0][mask]=ans;
        return ans;
    }
    
    public int numDupDigitsAtMostN(int n) {
        String s=String.valueOf(n);
        int sz=s.length();
        int[][][]dp=new int[sz+1][2][1<<10];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        int cnt=f(0,s,true,0,dp);
        int tot=n;
        return tot-(cnt-1);
    }
}
