package leetcode.dp.lc_2719_count_of_integers.java;

// Problem: Count of Integers
// Approach 2/2: Digit DP + Memoization | Position + Tight + Digit Sum State | O(L × MaxSum × 10)
// Source: https://leetcode.com/problems/count-of-integers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2719 - Count of Integers (Hard)
 *
 * You are given two numeric strings num1 and num2 and two integers max_sum and min_sum. We denote an
 * integer x to be good if:
 *
 * - num1 <= x <= num2
 *
 * - min_sum <= digit_sum(x) <= max_sum.
 *
 * Return the number of good integers. Since the answer may be large, return it modulo 10^9 + 7.
 *
 * Note that digit_sum(x) denotes the sum of the digits of x.
 *
 * Example 1:
 *
 * Input: num1 = "1", num2 = "12", min_sum = 1, max_sum = 8
 * Output: 11
 * Explanation: There are 11 integers whose sum of digits lies between 1 and 8 are 1,2,3,4,5,6,7,8,10,11,
 * and 12. Thus, we return 11.
 *
 * Example 2:
 *
 * Input: num1 = "1", num2 = "5", min_sum = 1, max_sum = 5
 * Output: 5
 * Explanation: The 5 integers whose sum of digits lies between 1 and 5 are 1,2,3,4, and 5. Thus, we return 5.
 *
 * Constraints:
 *
 * - 1 <= num1 <= num2 <= 10^22
 *
 * - 1 <= min_sum <= max_sum <= 400
 */
public class Solution2719_CountOfIntegers_Approach2 {
    int mod=1000000007;
    private String subtractOne(String s) {
        char[] arr = s.toCharArray();
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] > '0') {
                arr[i]--;
                break;
            }
            arr[i] = '9';
        }
        int start = 0;
        while (start < arr.length - 1 && arr[start] == '0') {
            start++;
        }
        return new String(arr, start, arr.length - start);
    }
    private int solve(int pos,boolean tight,int currSum,int mn,int mx,int len,String digits,int[][] dp){
        if(currSum>mx) return 0;
        if(pos==len){
           if(currSum>=mn && currSum<=mx) return 1;
           return 0;
        }
        if(!tight && dp[pos][currSum]!=-1) return dp[pos][currSum];

        int limit= tight ? digits.charAt(pos)-'0' : 9;
        long ans=0;

        for(int digit=0;digit<=limit;digit++){
            boolean newTight= tight && (digit == limit);
            ans+=solve(pos+1,newTight,currSum+digit,mn,mx,len,digits,dp);
            ans=ans%mod;
        }
        if(!tight) dp[pos][currSum]=(int)ans;
        return (int)ans;
    }
    public int count(String num1, String num2, int min_sum, int max_sum) {
        num1=subtractOne(num1);
        int[][] dp1=new int[num2.length()][23*9+1];
        for(int i=0;i<num2.length();i++){
            Arrays.fill(dp1[i],-1);
        }
        int[][] dp2=new int[num1.length()][23*9+1];
        for(int i=0;i<num1.length();i++){
            Arrays.fill(dp2[i],-1);
        }
        return (solve(0,true,0,min_sum,max_sum,num2.length(),num2,dp1)-solve(0,true,0,min_sum,max_sum,num1.length(),num1,dp2)+mod)%mod;
    }
}
