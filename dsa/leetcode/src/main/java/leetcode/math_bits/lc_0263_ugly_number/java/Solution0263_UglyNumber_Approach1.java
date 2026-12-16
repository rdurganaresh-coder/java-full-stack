package leetcode.math_bits.lc_0263_ugly_number.java;

// Problem: Ugly Number
// Approach 1/2: Beginner Friendly Solution Using Only LogN Time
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
public class Solution0263_UglyNumber_Approach1 {
    public boolean isUgly(int n) {
        if(n<=0) return false;
        while(n>1){
            if(n%2==0) n /=2;
            else if(n%3==0) n /= 3;
            else if(n%5==0) n /= 5;
            else return false;
        }
        return true;
    }
}
