package leetcode.math_bits.lc_3536_maximum_product_of_two_digits.java;

// Problem: Maximum Product of Two Digits
// Approach 3/3:   4 Different Approaches✅ | Brute Force ➜ Heap ➜ Counting ➜ Optimal🔥 | Interview Friendly
// Source: https://leetcode.com/problems/maximum-product-of-two-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3536 - Maximum Product of Two Digits (Easy)
 *
 * You are given a positive integer n.
 *
 * Return the maximum product of any two digits in n.
 *
 * Note: You may use the same digit twice if it appears more than once in n.
 *
 * Example 1:
 *
 * Input: n = 31
 *
 * Output: 3
 *
 * Explanation:
 *
 * - The digits of n are [3, 1].
 *
 * - The possible products of any two digits are: 3 * 1 = 3.
 *
 * - The maximum product is 3.
 *
 * Example 2:
 *
 * Input: n = 22
 *
 * Output: 4
 *
 * Explanation:
 *
 * - The digits of n are [2, 2].
 *
 * - The possible products of any two digits are: 2 * 2 = 4.
 *
 * - The maximum product is 4.
 *
 * Example 3:
 *
 * Input: n = 124
 *
 * Output: 8
 *
 * Explanation:
 *
 * - The digits of n are [1, 2, 4].
 *
 * - The possible products of any two digits are: 1 * 2 = 2, 1 * 4 = 4, 2 * 4 = 8.
 *
 * - The maximum product is 8.
 *
 * Constraints:
 *
 * - 10 <= n <= 10^9
 */
public class Solution3536_MaximumProductOfTwoDigits_Approach3 {
    public int maxProduct(int n) {
        int max1 = -1 , max2 = -1;
        while(n != 0){
            int rem = n % 10;
            if(max1 <= rem){
                max2 = max1;
                max1 = rem;
            }
            else if(max2 < rem){
                max2 = rem;
            }
            n /= 10;
        }
        return max1 * max2;
    }
}
