package leetcode.binary_search.lc_0878_nth_magical_number.java;

// Problem: Nth Magical Number
// Approach 2/2: Java Solution
// Source: https://leetcode.com/problems/nth-magical-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #878 - Nth Magical Number (Hard)
 *
 * A positive integer is magical if it is divisible by either a or b.
 *
 * Given the three integers n, a, and b, return the n^th magical number. Since the answer may be very large,
 * return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 1, a = 2, b = 3
 * Output: 2
 *
 * Example 2:
 *
 * Input: n = 4, a = 2, b = 3
 * Output: 6
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 *
 * - 2 <= a, b <= 4 * 10^4
 */
public class Solution0878_NthMagicalNumber_Approach2 {
    public long LCM(int a, int b){
        return (a*(long)b)/GCD(a,b);
    }
    public long GCD(int a,int b){
        if(b==0)return a;
        return GCD(b,a%b);
    }
    public int nthMagicalNumber(int n, int a, int b) {
        long ans=0;
        long start=Math.min(a,b);
        long end=(long)n*Math.min(a,b);
        long lcm=LCM(a,b);
        long mod=1000000007;
        while(start<=end){
            long mid= start+(end-start)/2;
            long multiples=mid/a +mid/b-mid/lcm;
            if(multiples>=n){
                ans=mid;
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        ans= ans%mod;
        return (int)(ans);
    }
}
