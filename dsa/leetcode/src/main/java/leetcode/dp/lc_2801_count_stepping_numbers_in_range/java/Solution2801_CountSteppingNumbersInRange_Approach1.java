package leetcode.dp.lc_2801_count_stepping_numbers_in_range.java;

// Problem: Count Stepping Numbers in Range
// Approach 1/2: Digit DP | Java | Beginner-friendly
// Source: https://leetcode.com/problems/count-stepping-numbers-in-range/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2801 - Count Stepping Numbers in Range (Hard)
 *
 * Given two positive integers low and high represented as strings, find the count of stepping numbers in
 * the inclusive range [low, high].
 *
 * A stepping number is an integer such that all of its adjacent digits have an absolute difference of exactly 1.
 *
 * Return an integer denoting the count of stepping numbers in the inclusive range [low, high].
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Note: A stepping number should not have a leading zero.
 *
 * Example 1:
 *
 * Input: low = "1", high = "11"
 * Output: 10
 * Explanation: The stepping numbers in the range [1,11] are 1, 2, 3, 4, 5, 6, 7, 8, 9 and 10. There are a
 * total of 10 stepping numbers in the range. Hence, the output is 10.
 *
 * Example 2:
 *
 * Input: low = "90", high = "101"
 * Output: 2
 * Explanation: The stepping numbers in the range [90,101] are 98 and 101. There are a total of 2 stepping
 * numbers in the range. Hence, the output is 2.
 *
 * Constraints:
 *
 * - 1 <= int(low) <= int(high) < 10^100
 *
 * - 1 <= low.length, high.length <= 100
 *
 * - low and high consist of only digits.
 *
 * - low and high don't have any leading zeros.
 */
public class Solution2801_CountSteppingNumbersInRange_Approach1 {
    static int [][][][] dp;
    static int mod = 1000000007;
    static int solve(String t , int index , boolean tight,int prev,boolean lz){
        if(index==t.length()) return lz?0:1;
        if( dp[index][tight?1:0][prev][lz?1:0]!=-1) return  dp[index][tight?1:0][prev][lz?1:0];
        int lb=0;
        int ub= tight?t.charAt(index)-'0':9;
        int ans=0;
        for(int i=0;i<=ub;i++){
            boolean ntight = tight && i==ub;
            if(lz & i==0) ans=(ans+solve(t,index+1,ntight,i,lz))%mod;
            else if(lz)ans=(ans+solve(t,index+1,ntight,i,false))%mod;
            else{
                if(Math.abs(prev-i)==1){
                    ans=(ans+solve(t,index+1,ntight,i,false))%mod;
                }
            }

        }
        return dp[index][tight?1:0][prev][lz?1:0]=ans;
    }
    static String minusOne(String s){

    char[] arr = s.toCharArray();

    int i = arr.length - 1;

    while(i >= 0){

        if(arr[i] > '0'){
            arr[i]--;
            break;
        }

        arr[i] = '9';
        i--;
    }

  
    int start = 0;

    while(start < arr.length - 1 && arr[start] == '0'){
        start++;
    }

    return new String(arr, start, arr.length - start);
}
    public int countSteppingNumbers(String low, String high) {
      
        dp= new int[101][2][10][2];
        for(int [][][] one : dp){
            for(int [][] two: one){
                for(int [] three : two) Arrays.fill(three,-1);
            }
        }
       int a = solve(high,0,true,0,true);
       for(int [][][] one : dp){
            for(int [][] two: one){
                for(int [] three : two) Arrays.fill(three,-1);
            }
        }
       int b= solve( minusOne(low),0,true,0,true);
       return (a - b + mod) % mod;
    }
}
