package leetcode.math_bits.lc_0263_ugly_number.java;

// Problem: Ugly Number
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/ugly-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #263 - Ugly Number (Easy)
 *
 * An ugly number is a positive integer which does not have a prime factor other than 2, 3, and 5.
 *
 * Given an integer n, return true if n is an ugly number.
 *
 * Example 1:
 *
 * Input: n = 6
 * Output: true
 * Explanation: 6 = 2 x 3
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: true
 * Explanation: 1 has no prime factors.
 *
 * Example 3:
 *
 * Input: n = 14
 * Output: false
 * Explanation: 14 is not ugly since it includes the prime factor 7.
 *
 * Constraints:
 *
 * - -2^31 <= n <= 2^31 - 1
 */
public class Solution0263_UglyNumber_Approach2 {
    public boolean isUgly(int n) {
        if(n <= 0)
            return false;
        
        for(int p: new int[] {2, 3, 5})
            while(n % p == 0)
                n = n / p;
        return n == 1;
    }
}
