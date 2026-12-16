package leetcode.math_bits.lc_0507_perfect_number.java;

// Problem: Perfect Number
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/perfect-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #507 - Perfect Number (Easy)
 *
 * A perfect number is a positive integer that is equal to the sum of its positive divisors, excluding the
 * number itself. A divisor of an integer x is an integer that can divide x evenly.
 *
 * Given an integer n, return true if n is a perfect number, otherwise return false.
 *
 * Example 1:
 *
 * Input: num = 28
 * Output: true
 * Explanation: 28 = 1 + 2 + 4 + 7 + 14
 * 1, 2, 4, 7, and 14 are all divisors of 28.
 *
 * Example 2:
 *
 * Input: num = 7
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= num <= 10^8
 */
public class Solution0507_PerfectNumber_Approach3 {
    public boolean checkPerfectNumber(int num) {
            if (num <= 0) {
                return false;
            }
            int sum = 0;
            for (int i = 1; i * i <= num; i++) {
                if (num % i == 0) {
                    sum += i;
                    if (i * i != num) {
                        sum += num / i;
                    }
    
                }
            }
            return sum - num == num;
        }
    }
}
