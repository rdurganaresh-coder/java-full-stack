package leetcode.math_bits.lc_1015_smallest_integer_divisible_by_k.java;

// Problem: Smallest Integer Divisible by K
// Approach 2/3: ☠️Super Duper Easy Solution☠️ Just Remainder Trick 🔥🔥
// Source: https://leetcode.com/problems/smallest-integer-divisible-by-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1015 - Smallest Integer Divisible by K (Medium)
 *
 * Given a positive integer k, you need to find the length of the smallest positive integer n such that n is
 * divisible by k, and n only contains the digit 1.
 *
 * Return the length of n. If there is no such n, return -1.
 *
 * Note: n may not fit in a 64-bit signed integer.
 *
 * Example 1:
 *
 * Input: k = 1
 * Output: 1
 * Explanation: The smallest answer is n = 1, which has length 1.
 *
 * Example 2:
 *
 * Input: k = 2
 * Output: -1
 * Explanation: There is no such positive integer n divisible by 2.
 *
 * Example 3:
 *
 * Input: k = 3
 * Output: 3
 * Explanation: The smallest answer is n = 111, which has length 3.
 *
 * Constraints:
 *
 * - 1 <= k <= 10^5
 */
public class Solution1015_SmallestIntegerDivisibleByK_Approach2 {
    public int smallestRepunitDivByK(int k) {
        if(k==1) return 1;

        // Numbers made of only 1s can NEVER be divisible by 2 or 5
        if(k%2==0 || k%5==0) return -1;

        int rem = 0;
        for(int i=1;i<=k;i++){
            rem = (rem*10+1)%k;
            if(rem==0) return i;
        }
        return -1;
    }
}
