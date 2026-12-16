package leetcode.math_bits.lc_0342_power_of_four.java;

// Problem: Power of Four
// Approach 3/3: ✅ Simple Trick 💡 | 100% Runtime Beat ⚡🧩🚀 Bitmask Magic 🎯 | 🔍 Power of Four via O(1) Check 🪄
// Source: https://leetcode.com/problems/power-of-four/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #342 - Power of Four (Easy)
 *
 * Given an integer n, return true if it is a power of four. Otherwise, return false.
 *
 * An integer n is a power of four, if there exists an integer x such that n == 4^x.
 *
 * Example 1:
 *
 * Input: n = 16
 * Output: true
 *
 * Example 2:
 *
 * Input: n = 5
 * Output: false
 *
 * Example 3:
 *
 * Input: n = 1
 * Output: true
 *
 * Constraints:
 *
 * - -2^31 <= n <= 2^31 - 1
 *
 * Follow up: Could you solve it without loops/recursion?
 */
public class Solution0342_PowerOfFour_Approach3 {
    public boolean isPowerOfFour(int n) {
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }
}
