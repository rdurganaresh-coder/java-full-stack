package leetcode.math_bits.lc_2544_alternating_digit_sum.java;

// Problem: Alternating Digit Sum
// Approach 1/1: 💯 Beats 100% | No String Conversion | Beginner-Friendly Solution | Java | C++ | Python
// Source: https://leetcode.com/problems/alternating-digit-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2544 - Alternating Digit Sum (Easy)
 *
 * You are given a positive integer n. Each digit of n has a sign according to the following rules:
 *
 * - The most significant digit is assigned a positive sign.
 *
 * - Each other digit has an opposite sign to its adjacent digits.
 *
 * Return the sum of all digits with their corresponding sign.
 *
 * Example 1:
 *
 * Input: n = 521
 * Output: 4
 * Explanation: (+5) + (-2) + (+1) = 4.
 *
 * Example 2:
 *
 * Input: n = 111
 * Output: 1
 * Explanation: (+1) + (-1) + (+1) = 1.
 *
 * Example 3:
 *
 * Input: n = 886996
 * Output: 0
 * Explanation: (+8) + (-8) + (+6) + (-9) + (+9) + (-6) = 0.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 */
public class Solution2544_AlternatingDigitSum {
    public int alternateDigitSum(int n) {
        int sum0=0, sum1=0, count=0;
        while( n!=0)
        { 
            if(count%2==0)
            {
                sum0+=n%10;
            }
            else
            {
                sum1+=n%10;
            }
            n/=10;
            count++;

        }
        if(count%2==0)
        {
            return sum1-sum0;
        }
        return sum0-sum1;
    }
}
