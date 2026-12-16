package leetcode.math_bits.lc_0166_fraction_to_recurring_decimal.java;

// Problem: Fraction to Recurring Decimal
// Approach 1/2: 🌟 Beats 100.00% 👏 || Easy and Step-by-Step Breakdown 💯🔥
// Source: https://leetcode.com/problems/fraction-to-recurring-decimal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #166 - Fraction to Recurring Decimal (Medium)
 *
 * Given two integers representing the numerator and denominator of a fraction, return the fraction in
 * string format.
 *
 * If the fractional part is repeating, enclose the repeating part in parentheses
 *
 * If multiple answers are possible, return any of them.
 *
 * It is guaranteed that the length of the answer string is less than 10^4 for all the given inputs.
 *
 * Note that if the fraction can be represented as a finite length string, you must return it.
 *
 * Example 1:
 *
 * Input: numerator = 1, denominator = 2
 * Output: "0.5"
 *
 * Example 2:
 *
 * Input: numerator = 2, denominator = 1
 * Output: "2"
 *
 * Example 3:
 *
 * Input: numerator = 4, denominator = 333
 * Output: "0.(012)"
 *
 * Constraints:
 *
 * - -2^31 <= numerator, denominator <= 2^31 - 1
 *
 * - denominator != 0
 */
public class Solution0166_FractionToRecurringDecimal_Approach1 {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";

        StringBuilder res = new StringBuilder();
        if ((numerator < 0) ^ (denominator < 0)) res.append('-');

        long n = Math.abs((long) numerator);
        long d = Math.abs((long) denominator);

        res.append(n / d);
        long rem = n % d;
        if (rem == 0) return res.toString();

        res.append('.');
        Map<Long, Integer> seen = new HashMap<>();

        while (rem != 0) {
            if (seen.containsKey(rem)) {
                int pos = seen.get(rem);
                res.insert(pos, "(");
                res.append(')');
                break;
            }
            seen.put(rem, res.length());
            rem *= 10;
            res.append(rem / d);
            rem = rem % d;
        }
        return res.toString();
    }
}
