package leetcode.math_bits.lc_1780_check_if_number_is_a_sum_of_powers_of_three.java;

// Problem: Check if Number is a Sum of Powers of Three
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/check-if-number-is-a-sum-of-powers-of-three/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1780 - Check if Number is a Sum of Powers of Three (Medium)
 *
 * Given an integer n, return true if it is possible to represent n as the sum of distinct powers of three.
 * Otherwise, return false.
 *
 * An integer y is a power of three if there exists an integer x such that y == 3^x.
 *
 * Example 1:
 *
 * Input: n = 12
 * Output: true
 * Explanation: 12 = 3^1 + 3^2
 *
 * Example 2:
 *
 * Input: n = 91
 * Output: true
 * Explanation: 91 = 3^0 + 3^2 + 3^4
 *
 * Example 3:
 *
 * Input: n = 21
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= n <= 10^7
 */
public class Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2 {

    public boolean checkPowersOfThree(int n) {
        int power = 0;

        // Find the largest power that is smaller or equal to n
        while (Math.pow(3, power) <= n) {
            power++;
        }

        while (n > 0) {
            // Subtract current power from n
            if (n >= Math.pow(3, power)) {
                n -= (int) Math.pow(3, power);
            }
            // We cannot use the same power twice
            if (n >= Math.pow(3, power)) {
                return false;
            }
            // Move to the next lower power
            power--;
        }

        // n has reached 0
        return true;
    }
}
