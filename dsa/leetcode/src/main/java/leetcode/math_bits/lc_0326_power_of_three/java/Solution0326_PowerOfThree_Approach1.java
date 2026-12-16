package leetcode.math_bits.lc_0326_power_of_three.java;

// Problem: Power of Three
// Approach 1/2: 🔥🚀 100% Fast & Easy 🧩| 💡💡Power of Three Check 🧩|  Lightning Fast & Intuitive Solution 🚀✨💡
// Source: https://leetcode.com/problems/power-of-three/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #326 - Power of Three (Easy)
 *
 * Given an integer n, return true if it is a power of three. Otherwise, return false.
 *
 * An integer n is a power of three, if there exists an integer x such that n == 3^x.
 *
 * Example 1:
 *
 * Input: n = 27
 * Output: true
 * Explanation: 27 = 3^3
 *
 * Example 2:
 *
 * Input: n = 0
 * Output: false
 * Explanation: There is no x where 3^x = 0.
 *
 * Example 3:
 *
 * Input: n = -1
 * Output: false
 * Explanation: There is no x where 3^x = (-1).
 *
 * Constraints:
 *
 * - -2^31 <= n <= 2^31 - 1
 *
 * Follow up: Could you solve it without loops/recursion?
 */
public class Solution0326_PowerOfThree_Approach1 {
    public boolean isPowerOfThree(int n) {
        int maxPowerOf3 = 1162261467; // 3^19 is the largest power of 3 in int range
        return n > 0 && maxPowerOf3 % n == 0;
    }
}
