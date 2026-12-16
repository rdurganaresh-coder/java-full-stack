package leetcode.dp.lc_3352_count_k_reducible_numbers_less_than_n.java;

// Problem: Count K-Reducible Numbers Less Than N
// Approach 2/3: EASY JAVA SOLUTION
// Source: https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3352 - Count K-Reducible Numbers Less Than N (Hard)
 *
 * You are given a binary string s representing a number n in its binary form.
 *
 * You are also given an integer k.
 *
 * An integer x is called k-reducible if performing the following operation at most k times reduces it to 1:
 *
 * - Replace x with the count of set bits in its binary representation.
 *
 * For example, the binary representation of 6 is "110". Applying the operation once reduces it to 2 (since
 * "110" has two set bits). Applying the operation again to 2 (binary "10") reduces it to 1 (since "10" has
 * one set bit).
 *
 * Return an integer denoting the number of positive integers less than n that are k-reducible.
 *
 * Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: s = "111", k = 1
 *
 * Output: 3
 *
 * Explanation:
 *
 * n = 7. The 1-reducible integers less than 7 are 1, 2, and 4.
 *
 * Example 2:
 *
 * Input: s = "1000", k = 2
 *
 * Output: 6
 *
 * Explanation:
 *
 * n = 8. The 2-reducible integers less than 8 are 1, 2, 3, 4, 5, and 6.
 *
 * Example 3:
 *
 * Input: s = "1", k = 3
 *
 * Output: 0
 *
 * Explanation:
 *
 * There are no positive integers less than n = 1, so the answer is 0.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 800
 *
 * - s has no leading zeros.
 *
 * - s consists only of the characters '0' and '1'.
 *
 * - 1 <= k <= 5
 */
public class Solution3352_CountKReducibleNumbersLessThanN_Approach2 {
    long facts[];
    long invfacts[];
    int MOD=1000_000_007;
    long power(long a,long b){
        if(b==0) return 1;
        long half=power(a,b/2)%MOD;
        long halfsquare=(half*half)%MOD;
        if(b%2==0) return halfsquare;
        else return (a*halfsquare)%MOD;
    }
    void initFactorial(int n){
        facts=new long[n+1];
        invfacts=new long[n+1];
        facts[0]=1;
        for(int i=1;i<=n;i++)
            facts[i]=(facts[i-1]*i)%MOD;
        
        for (int i = n; i >= 0; i--)
            invfacts[i] = power(facts[i], MOD - 2);
    }
    long nCr(int n,int r){
        if(r<0 || r>n) return 0;
        return (facts[n]%MOD* invfacts[r]%MOD * invfacts[n-r]%MOD)%MOD;
    }
    public int countKReducibleNumbers(String s, int k) {
         int n = s.length();
        initFactorial(n);

        int[] dp = new int[n + 1];
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            int bits = Integer.bitCount(i);
            dp[i] = 1 + dp[bits];
        }

        List<Integer> valid = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (dp[i] <= k)
                valid.add(i);
        }

        long count = 0;
        int ones = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                int rem=n-i-1;
                for(int tar:valid){
                    int need=tar-ones;
                    count=(count+nCr(rem,need))%MOD;
                }
                ones++;
            }
        }

        return (int) count;
    }
}
