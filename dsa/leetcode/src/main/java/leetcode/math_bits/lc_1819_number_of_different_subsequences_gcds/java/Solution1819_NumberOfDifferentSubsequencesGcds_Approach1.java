package leetcode.math_bits.lc_1819_number_of_different_subsequences_gcds.java;

// Problem: Number of Different Subsequences GCDs
// Approach 1/2: mloglog(m) + n*d(m) solution (where d(k) is subpolynomial in average case) using lpf sieve
// Source: https://leetcode.com/problems/number-of-different-subsequences-gcds/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1819 - Number of Different Subsequences GCDs (Hard)
 *
 * You are given an array nums that consists of positive integers.
 *
 * The GCD of a sequence of numbers is defined as the greatest integer that divides all the numbers in the
 * sequence evenly.
 *
 * - For example, the GCD of the sequence [4,6,16] is 2.
 *
 * A subsequence of an array is a sequence that can be formed by removing some elements (possibly none) of
 * the array.
 *
 * - For example, [2,5,10] is a subsequence of [1,2,1,2,4,1,5,10].
 *
 * Return the number of different GCDs among all non-empty subsequences of nums.
 *
 * Example 1:
 *
 * Input: nums = [6,10,3]
 * Output: 5
 * Explanation: The figure shows all the non-empty subsequences and their GCDs.
 * The different GCDs are 6, 10, 3, 2, and 1.
 *
 * Example 2:
 *
 * Input: nums = [5,15,40,5,6]
 * Output: 7
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 2 * 10^5
 */
public class Solution1819_NumberOfDifferentSubsequencesGcds_Approach1 {
    public int countDifferentSubsequenceGCDs(int[] nums) {
        int max = 0;
        for(int num : nums) max = Math.max(max, num);
        boolean[] seen = new boolean[max + 1];
        boolean[] isGCD = new boolean[max + 1];
        isGCD[1] = true; //set this for now to avoid ones, process ones later through a cumulative gcf.
        seen[1] = true;
        int[] gcdOfMults = new int[max + 1];
        int res = 1;
        int[] lpf = sieveLpf(max);
        for(int num : nums) {
            if(seen[num]) continue;
            seen[num] = true;
            if(!isGCD[num]) res++; 
            isGCD[num] = true;
            int[] factors = new int[1];
            factors[0] = 1;

            int s = num;
            while(s > 1) {
                int f = lpf[s], cnt = 1;
                while(lpf[s] == f) {
                    cnt++;
                    s /= f;
                }
                int m = factors.length;
                int[] newFactors = new int[m * cnt];
                for(int j = 0, c = 1; j < cnt; j++, c*=f) {
                    for(int i = 0; i < m; i++) {
                        newFactors[j*m + i] = factors[i]*c;
                    }
                }
                factors = newFactors;
            }

            for(int factor : factors) {
                if(factor == 1 || factor == num) continue;
                if(isGCD[factor]) continue;
                int remFactor = num / factor; 
                if(gcdOfMults[factor] == 0) {
                    gcdOfMults[factor] = remFactor;
                } else {
                    int next = gcd(gcdOfMults[factor], remFactor);
                    if(next == 1) {
                        isGCD[factor] = true;
                        res++;
                    }
                    gcdOfMults[factor] = next;
                }
            }
        
        }
        int cumGcd = nums[0];
        for(int num : nums) {
            cumGcd = gcd(num, cumGcd);
        }
        if(cumGcd != 1) res--;

        return res;
    }

    private int gcd(int a, int b) {
        return a % b == 0 ? b : gcd(b, a % b);
    }
    private int[] sieveLpf(int n) {
        int[] lpf = new int[n+1];
        for(int i = 3; i <= n; i += 2) {
            lpf[i-1] = 2;
            if(lpf[i] != 0) continue;
            lpf[i] = i;
            if(i > 1000) continue;
            for(int j = i*i; j <= n; j += 2*i) {
                if(lpf[j] == 0) lpf[j] = i;
            }
        }
        if(n % 2 == 0) lpf[n] = 2;
        return lpf;
    }
}
