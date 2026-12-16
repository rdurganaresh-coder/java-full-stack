package leetcode.dp.lc_0357_count_numbers_with_unique_digits.java;

// Problem: Count Numbers with Unique Digits
// Approach 1/1: 100% beats! DONE USING FOUR DIFFERENT APPROACH.
// Source: https://leetcode.com/problems/count-numbers-with-unique-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #357 - Count Numbers with Unique Digits (Medium)
 *
 * Given an integer n, return the count of all numbers with unique digits, x, where 0 <= x < 10^n.
 *
 * Example 1:
 *
 * Input: n = 2
 * Output: 91
 * Explanation: The answer should be the total numbers in the range of 0 <= x < 100, excluding
 * 11,22,33,44,55,66,77,88,99
 *
 * Example 2:
 *
 * Input: n = 0
 * Output: 1
 *
 * Constraints:
 *
 * - 0 <= n <= 8
 */
public class Solution0357_CountNumbersWithUniqueDigits {

    public int countNumbersWithUniqueDigits(int n) {
        int res[] = new int[n+1];
        res[0] = 1;

        for(int i=1;i<=n;i++){
            int j = i-1, m = 9, val = 9;
            while(j>0){
                val*=m;
                m--;
                j--;
            }
            res[i] = val+res[i-1];
        }
        return res[n];
    }
}
