package leetcode.dp.lc_1977_number_of_ways_to_separate_numbers.java;

// Problem: Number of Ways to Separate Numbers
// Approach 1/3: [Java] Using LCP and DP to get O(n^2) in time 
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
public class Solution1977_NumberOfWaysToSeparateNumbers_Approach1 {
    private static final int MOD = 1000000007;
    
    public int numberOfCombinations(String num) {
        if (num.charAt(0) == '0') return 0;
        
        int len = num.length();
        
        // LCP preprocessing for O(1) string comparison
        int[][] lcp = new int[len + 1][len + 1];
        for (int i = len - 1; i >= 0; i--) {
            for (int j = len - 1; j >= 0; j--) {
                if (num.charAt(i) == num.charAt(j)) {
                    lcp[i][j] = lcp[i + 1][j + 1] + 1;
                }
            }
        }
        
        long[] opts = new long[len + 1];
        long[] acc = new long[len + 1];
        
        // iterate over all possible lengths
        for (int n = 1; n <= len; n++) {
            // opts[n] - can we start a number of length n at position n-1?
            opts[n] = (n == len || num.charAt(n) != '0') ? 1 : 0;
            
            for (int i = n + 1; i <= len; i++) {
                if (i < len && num.charAt(i) == '0') {
                    opts[i] = 0;
                    continue;
                }
                
                // two cases:
                // 1. previous number longer than current: acc[i-n]
                // 2. previous number same length as current: opts[i-n] if comparison valid
                long result = acc[i - n];
                
                if (opts[i - n] > 0 && i >= 2 * n) {
                    if (compare(num, i - 2*n, i - n - 1, i - n, i - 1, lcp) <= 0) {
                        result = (result + opts[i - n]) % MOD;
                    }
                }
                
                opts[i] = result;
            }
            
            for (int i = n; i <= len; i++) {
                acc[i] = (acc[i] + opts[i]) % MOD;
            }
        }
        
        return (int) acc[len];
    }
    
    // O(1) comparison using LCP
    private int compare(String s, int i1, int j1, int i2, int j2, int[][] lcp) {
        int len1 = j1 - i1 + 1;
        int len2 = j2 - i2 + 1;
        
        if (len1 != len2) return Integer.compare(len1, len2);
        
        int common = lcp[i1][i2];
        if (common >= len1) return 0;
        
        return Character.compare(s.charAt(i1 + common), s.charAt(i2 + common));
    }
}
