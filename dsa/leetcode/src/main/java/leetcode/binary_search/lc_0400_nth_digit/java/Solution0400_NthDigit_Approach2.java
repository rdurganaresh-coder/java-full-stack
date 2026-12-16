package leetcode.binary_search.lc_0400_nth_digit.java;

// Problem: Nth Digit
// Approach 2/2: easy java solution
// Source: https://leetcode.com/problems/nth-digit/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #400 - Nth Digit (Medium)
 *
 * Given an integer n, return the n^th digit of the infinite integer sequence [1, 2, 3, 4, 5, 6, 7, 8, 9,
 * 10, 11, ...].
 *
 * Example 1:
 *
 * Input: n = 3
 * Output: 3
 *
 * Example 2:
 *
 * Input: n = 11
 * Output: 0
 * Explanation: The 11^th digit of the sequence 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, ... is a 0, which is part
 * of the number 10.
 *
 * Constraints:
 *
 * - 1 <= n <= 2^31 - 1
 */
public class Solution0400_NthDigit_Approach2 {
    public int findNthDigit(int n) {
        long len=1,c=9,s=1;
        while(n>len*c){
        n-=len*c;
        len++;
        c*=10;
        s*=10;

    }
    s+=(n-1)/len;
    return String.valueOf(s).charAt((n-1)%(int)len)- '0';
}
}
