package leetcode.math_bits.lc_1362_closest_divisors.java;

// Problem: Closest Divisors
// Approach 2/3: Simple Beginner Friendly Explanation 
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
public class Solution1362_ClosestDivisors_Approach2 {
    public int[] closestDivisors(int num) {
        int[] ans = new int[2];
        int minDiff = Integer.MAX_VALUE;
        
        for (int x : new int[]{num+1, num+2}) {
            for (int i = 1; i * i <= x; i++) {
                if (x % i == 0) {
                    int j = x / i;
                    if (Math.abs(i - j) < minDiff) {
                        minDiff = Math.abs(i - j);
                        ans[0] = i;
                        ans[1] = j;
                    }
                    if (i == j) return new int[]{i, j};
                }
            }
        }
        return ans;
    }
}
