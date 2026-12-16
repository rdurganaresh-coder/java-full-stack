package leetcode.math_bits.lc_0504_base_7.java;

// Problem: Base 7
// Approach 1/2: Beats 100%✅| One-line Code & Proper Maths Solution| JAVA/C++/Python/JS | Easy and Optimized Solution
// Source: https://leetcode.com/problems/base-7/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #504 - Base 7 (Easy)
 *
 * Given an integer num, return a string of its base 7 representation.
 *
 * Example 1:
 *
 * Input: num = 100
 * Output: "202"
 *
 * Example 2:
 *
 * Input: num = -7
 * Output: "-10"
 *
 * Constraints:
 *
 * - -10^7 <= num <= 10^7
 */
public class Solution0504_Base7_Approach1 {
    public String convertToBase7(int num) {
        return Integer.toString(num, 7);
    }
}
// class Solution {
//     public String convertToBase7(int num) {
//         if (num == 0) return "0";

//         boolean negative = num < 0;
//         num = Math.abs(num);
//         StringBuilder sb = new StringBuilder();

//         while (num > 0) {
//             int rem = num % 7;
//             sb.append(rem);   // append remainder
//             num /= 7;         // divide by 7
//         }

//         if (negative) sb.append('-');

//         return sb.reverse().toString();
//     }
// }
