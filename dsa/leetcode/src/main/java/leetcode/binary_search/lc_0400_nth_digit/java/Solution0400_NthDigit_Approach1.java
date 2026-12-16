package leetcode.binary_search.lc_0400_nth_digit.java;

// Problem: Nth Digit
// Approach 1/2: Beats 100%🔥| Nth digit | Binary Search | Java | 0ms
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
public class Solution0400_NthDigit_Approach1 {
    public int findNthDigit(int n){

        long digitlength = 1;
        int start = 1;
        int end = 9;

        // digitlength*end = digits between the particular range
        // 1-9 , 10-99 , 100-999
        while(n > digitlength*end){
            n -= digitlength*end;
            digitlength++;
            start*=10;
            end*=10;
        }

        start += (n-1)/digitlength;
        String number = String.valueOf(start); // Exact number

        int index = (int) ((n - 1) % digitlength); // Exact digit 
        return number.charAt(index) - '0';
    
    }
}
