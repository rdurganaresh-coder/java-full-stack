package leetcode.math_bits.lc_2566_maximum_difference_by_remapping_a_digit.java;

// Problem: Maximum Difference by Remapping a Digit
// Approach 3/3: REGEXP | Elegant Solution || Beats all 100%
// Source: https://leetcode.com/problems/maximum-difference-by-remapping-a-digit/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2566 - Maximum Difference by Remapping a Digit (Easy)
 *
 * You are given an integer num. You know that Bob will sneakily remap one of the 10 possible digits (0 to
 * 9) to another digit.
 *
 * Return the difference between the maximum and minimum values Bob can make by remapping exactly one digit
 * in num.
 *
 * Notes:
 *
 * - When Bob remaps a digit d1 to another digit d2, Bob replaces all occurrences of d1 in num with d2.
 *
 * - Bob can remap a digit to itself, in which case num does not change.
 *
 * - Bob can remap different digits for obtaining minimum and maximum values respectively.
 *
 * - The resulting number after remapping can contain leading zeroes.
 *
 * Example 1:
 *
 * Input: num = 11891
 * Output: 99009
 * Explanation:
 * To achieve the maximum value, Bob can remap the digit 1 to the digit 9 to yield 99899.
 * To achieve the minimum value, Bob can remap the digit 1 to the digit 0, yielding 890.
 * The difference between these two numbers is 99009.
 *
 * Example 2:
 *
 * Input: num = 90
 * Output: 99
 * Explanation:
 * The maximum value that can be returned by the function is 99 (if 0 is replaced by 9) and the minimum
 * value that can be returned by the function is 0 (if 9 is replaced by 0).
 * Thus, we return 99.
 *
 * Constraints:
 *
 * - 1 <= num <= 10^8
 */
public class Solution2566_MaximumDifferenceByRemappingADigit_Approach3 {
    public int minMaxDifference(int num) {
        String s = Integer.toString(num);
        char firstNon9 = 0;
        char firstNon0 = 0;

        for (char c : s.toCharArray()) {
            if (firstNon9 == 0 && c >= '0' && c <= '8') firstNon9 = c;
            if (firstNon0 == 0 && c >= '1' && c <= '9') firstNon0 = c;
        }

        String maxStr = (firstNon9 != 0) ? s.replace(firstNon9, '9') : s;
        String minStr = (firstNon0 != 0) ? s.replace(firstNon0, '0') : s;

        return Integer.parseInt(maxStr) - Integer.parseInt(minStr);
    }
}
