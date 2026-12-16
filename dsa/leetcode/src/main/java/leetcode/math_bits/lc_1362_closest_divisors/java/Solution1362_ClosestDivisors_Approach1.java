package leetcode.math_bits.lc_1362_closest_divisors.java;

// Problem: Closest Divisors
// Approach 1/3: 🧠 **Greedy Math Approach** | 🔥 Efficient | ✅ Java | 🧩 Closest Divisors Problem
// Source: https://leetcode.com/problems/closest-divisors/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1362 - Closest Divisors (Medium)
 *
 * Given an integer num, find the closest two integers in absolute difference whose product equals num + 1
 * or num + 2.
 *
 * Return the two integers in any order.
 *
 * Example 1:
 *
 * Input: num = 8
 * Output: [3,3]
 * Explanation: For num + 1 = 9, the closest divisors are 3 & 3, for num + 2 = 10, the closest divisors are
 * 2 & 5, hence 3 & 3 is chosen.
 *
 * Example 2:
 *
 * Input: num = 123
 * Output: [5,25]
 *
 * Example 3:
 *
 * Input: num = 999
 * Output: [40,25]
 *
 * Constraints:
 *
 * - 1 <= num <= 10^9
 */
public class Solution1362_ClosestDivisors_Approach1 {
    public int[] closestDivisors(int num) {
        int[] result1 = getPair(num + 1);
        int[] result2 = getPair(num + 2);
        
        // Return the pair with smaller absolute difference
        if (Math.abs(result1[1] - result1[0]) <= Math.abs(result2[1] - result2[0])) {
            return result1;
        } else {
            return result2;
        }
    }

    // Helper to find closest divisor pair
    private int[] getPair(int num) {
        int sqrt = (int) Math.sqrt(num);
        for (int i = sqrt; i >= 1; i--) {
            if (num % i == 0) {
                return new int[]{i, num / i};
            }
        }
        return new int[]{1, num}; // fallback
    }
}
