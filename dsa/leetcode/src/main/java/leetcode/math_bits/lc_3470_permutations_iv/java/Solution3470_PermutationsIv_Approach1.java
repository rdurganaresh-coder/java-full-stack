package leetcode.math_bits.lc_3470_permutations_iv.java;

// Problem: Permutations IV
// Approach 1/3: Step by Step logic of how I got my Mathematical O(n^2) approach.
// Source: https://leetcode.com/problems/permutations-iv/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3470 - Permutations IV (Hard)
 *
 * Given two integers, n and k, an alternating permutation is a permutation of the first n positive integers
 * such that no two adjacent elements are both odd or both even.
 *
 * Return the k-th alternating permutation sorted in lexicographical order. If there are fewer than k valid
 * alternating permutations, return an empty list.
 *
 * Example 1:
 *
 * Input: n = 4, k = 6
 *
 * Output: [3,4,1,2]
 *
 * Explanation:
 *
 * The lexicographically-sorted alternating permutations of [1, 2, 3, 4] are:
 *
 * - [1, 2, 3, 4]
 *
 * - [1, 4, 3, 2]
 *
 * - [2, 1, 4, 3]
 *
 * - [2, 3, 4, 1]
 *
 * - [3, 2, 1, 4]
 *
 * - [3, 4, 1, 2]  6th permutation
 *
 * - [4, 1, 2, 3]
 *
 * - [4, 3, 2, 1]
 *
 * Since k = 6, we return [3, 4, 1, 2].
 *
 * Example 2:
 *
 * Input: n = 3, k = 2
 *
 * Output: [3,2,1]
 *
 * Explanation:
 *
 * The lexicographically-sorted alternating permutations of [1, 2, 3] are:
 *
 * - [1, 2, 3]
 *
 * - [3, 2, 1]  2nd permutation
 *
 * Since k = 2, we return [3, 2, 1].
 *
 * Example 3:
 *
 * Input: n = 2, k = 3
 *
 * Output: []
 *
 * Explanation:
 *
 * The lexicographically-sorted alternating permutations of [1, 2] are:
 *
 * - [1, 2]
 *
 * - [2, 1]
 *
 * There are only 2 alternating permutations, but k = 3, which is out of range. Thus, we return an empty list [].
 *
 * Constraints:
 *
 * - 1 <= n <= 100
 *
 * - 1 <= k <= 10^15
 */
public class Solution3470_PermutationsIv_Approach1 { 

    public static final long[] INT_RANGE_FACTORIALS = {1L, 1L, 2L, 6L, 24L, 120L, 720L, 5040L, 40320L, 362880L, 3628800L, 39916800L, 479001600L};
    public int[] permute(int n, long k) {
        if(n % 2 == 1) {
           return permuteOddN(n, k, makeOddArr(n), mak



Arr(n));
        } else {
            int[] res = new int[n];
            long t = factorialSquare(n/2 - 1); //t = (n/2 - 1)! * (n/2)! = ((n/2 - 1)!)^2 * (n/2)
            if(t < Long.MAX_VALUE) t *= (n/2); //bound t by max if the sq exceeds it so not to overflow, lower's won't overflow as max possible = 12!^2 * 13 < Long_MAX
            
            int startNumber = 1 + (int)((k-1)/t);
            if(startNumber > n) return new int[0];

            res[0] = startNumber;
            k %= t;
            if(k == 0) k = t;

            int[] evens = makeEvenArr(n), odds = makeOddArr(n);
     
            if(startNumber % 2 == 0) {
                evens = removeFromPolarityGroup(evens, startNumber/2 - 1);
            } else {
                odds = removeFromPolarityGroup(odds, startNumber/2);
            }

            int[] polarity1 = startNumber % 2 == 0 ? odds : evens;
            int[] polarity2 = startNumber % 2 == 0 ? evens : odds;
            int[] suffix =  permuteOddN(n-1, k, polarity1, polarity2);

            for(int i = 1; i < n; i++) {
                res[i] = suffix[i-1];
            }

            return res;
        }
        
    }

    private static int[] permuteOddN(int n, long k, int[] odds, int[] evens) {
        long prevTerm = oddChosenM(n, 0);
        if(prevTerm < k) return new int[0];

        int[] res = new int[n], polarityGroup = odds;
        for(int i = 0; i < n; i++) {
            k %= prevTerm; 
            if(k == 0) k = prevTerm;
            if(k == 0) { //this means k = prevTerm, so k was max perm possible from here, so just greedily maximize without needing to process further
                maximizePerm(res, evens, odds, i, n);
                break;
            }

            long term = oddChosenM(n, i+1);
            /*find the term group: if in the jth group: (j-1)*term < k <= j*term, so (j-1) < k/term <= j, this is equiv to floor((k-1)/term) = j-1. 
            this selects j-1th group, so +1 (doesn't need a +1 in code as this offset accounts for the 0 index arr vs 1 index group)*/
            int group = (int)((k-1)/term);
            
            if(i % 2 == 0) {
                res[i] = odds[group];
                odds = removeFromPolarityGroup(odds, group);
            } else {
                res[i] = evens[group];
                evens = removeFromPolarityGroup(evens, group);
            }
            prevTerm = term;
        }
        return res;
    }
    private static long oddChosenM(int n, int m) {
        long factSq = factorialSquare((n-m)/2);
        if(factSq == Long.MAX_VALUE) return Long.MAX_VALUE;
        return factSq * (m % 2 == 0 ? (n-m+1)/2 : 1);
    }
    
    private static long factorialSquare(int num) {
        if(num >= INT_RANGE_FACTORIALS.length) return Long.MAX_VALUE;
        return INT_RANGE_FACTORIALS[num]*INT_RANGE_FACTORIALS[num];
    }

    private static int[] removeFromPolarityGroup(int[] polarityGroup, int index) {
        int val = polarityGroup[index];
        int[] newPolGroup = new int[polarityGroup.length-1];

        for(int i = 0; i < index; i++) newPolGroup[i] = polarityGroup[i];
        for(int i = index; i < newPolGroup.length; i++) newPolGroup[i] = polarityGroup[i+1];
    
        return newPolGroup;
    }

    private static void maximizePerm(int[] res, int[] evens, int[] odds, int i, int n) {
        int evensRight = evens.length, oddsRight = odds.length;
        for(int j = i; j < n; j+=2) {
            if(i % 2 == 0) {
                res[j] = evens[--evensRight];
                if(j+1 < n) res[j+1] = odds[--oddsRight];
            } else {
                res[j] = odds[--oddsRight];
                if(j+1 < n) res[j+1] = evens[--evensRight];
            }
        }
    }

    private static int[] makeEvenArr(int n) {
        int[] evens = new int[n/2];
        for(int i = 0; i < evens.length; i++) {
            evens[i] = (2*(i+1));
        }
        return evens;
    }

    private static int[] makeOddArr(int n) {
        int[] odds = new int[(n+1)/2];
        for(int i = 0; i < odds.length; i++) {
            odds[i] = 2*i + 1;
        }
        return odds;
    }

    
}
