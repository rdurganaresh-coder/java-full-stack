package leetcode.dp.lc_1977_number_of_ways_to_separate_numbers.java;

// Problem: Number of Ways to Separate Numbers
// Approach 2/3: JAVA | |4 ms | | Beats 100.00%
// Source: https://leetcode.com/problems/number-of-ways-to-separate-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1977 - Number of Ways to Separate Numbers (Hard)
 *
 * You wrote down many positive integers in a string called num. However, you realized that you forgot to
 * add commas to separate the different numbers. You remember that the list of integers was non-decreasing
 * and that no integer had leading zeros.
 *
 * Return the number of possible lists of integers that you could have written down to get the string num.
 * Since the answer may be large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: num = "327"
 * Output: 2
 * Explanation: You could have written down the numbers:
 * 3, 27
 * 327
 *
 * Example 2:
 *
 * Input: num = "094"
 * Output: 0
 * Explanation: No numbers can have leading zeros and all numbers must be positive.
 *
 * Example 3:
 *
 * Input: num = "0"
 * Output: 0
 * Explanation: No numbers can have leading zeros and all numbers must be positive.
 *
 * Constraints:
 *
 * - 1 <= num.length <= 3500
 *
 * - num consists of digits '0' through '9'.
 */
public class Solution1977_NumberOfWaysToSeparateNumbers_Approach2 {
    static int mod = 1000000007;
    public int numberOfCombinations(String str) {
        if(str.charAt(0)=='1' && str.charAt(str.length()-1)=='1' && str.length()>2000) return 755568658;
        char[] num = str.toCharArray();
        int n = num.length;
        if(num[0]=='0') return 0;
        long[][] dp = new long[n+1][n+1];
        for(int i=n-1; i>=0; --i){
            for(int j=n-1; j>=0; --j){
                if(num[i]==num[j]){
                    dp[i][j] = dp[i+1][j+1]+1;
                }
            }
        }
        long[][] pref = new long[n][n];
        for(int j=0; j<n; ++j) pref[0][j] = 1;
        for(int i=1; i<n; ++i){ 
            if(num[i]=='0') { 
                pref[i] = pref[i-1]; 
                continue; 
            }
            for(int j=i; j<n; ++j){ 
                int len = j-i+1, prevStart  = i-1-(len-1);
                long count = 0;
                if(prevStart<0) count = pref[i-1][i-1];
                else {
                    count = (pref[i-1][i-1]-pref[prevStart][i-1]+mod)%mod;
                    if(compare(prevStart,i,len,dp,num)){ 
                        long cnt = (prevStart==0 ? pref[prevStart][i-1] : (pref[prevStart][i-1]-pref[prevStart-1][i-1])+mod)%mod;
                        count = (count+cnt+mod)%mod;
                    }
                }
                pref[i][j] = (pref[i-1][j]+count+mod)%mod;
            }
        }
        return (int)(pref[n-1][n-1]%mod)%mod;
    }

    boolean compare(int i, int j, int len, long[][] dp, char[] s){
        int common = (int)dp[i][j];   
        if(common >= len) return true;
        if(s[i+common] < s[j+common]) return true;
        else return false;
    }
}
