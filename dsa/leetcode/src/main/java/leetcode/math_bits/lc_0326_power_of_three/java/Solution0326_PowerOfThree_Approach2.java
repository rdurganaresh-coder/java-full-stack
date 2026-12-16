package leetcode.math_bits.lc_0326_power_of_three.java;

// Problem: Power of Three
// Approach 2/2: DIvison by 3 | Return in 1 - Line | With Example | O(1) & O(1) | C++ | Py | Java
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
public class Solution0326_PowerOfThree_Approach2 {
    public boolean isPowerOfThree(int n) {
        return n > 0 && 1162261467 % n == 0;
    }
}
