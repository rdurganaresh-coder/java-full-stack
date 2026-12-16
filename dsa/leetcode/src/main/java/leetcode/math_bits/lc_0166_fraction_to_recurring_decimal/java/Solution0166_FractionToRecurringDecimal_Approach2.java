package leetcode.math_bits.lc_0166_fraction_to_recurring_decimal.java;

// Problem: Fraction to Recurring Decimal
// Approach 2/2: Simple approach | Beats 100% || JAVA,C++,PYTHON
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
public class Solution0166_FractionToRecurringDecimal_Approach2 {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";

        StringBuilder result = new StringBuilder();
        // Handle sign
        if ((numerator < 0) ^ (denominator < 0)) result.append("-");

        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);

        // Integer part
        result.append(num / den);
        long remainder = num % den;
        if (remainder == 0) return result.toString();

        // Fractional part
        result.append(".");
        Map<Long, Integer> map = new HashMap<>();
        while (remainder != 0) {
            if (map.containsKey(remainder)) {
                int idx = map.get(remainder);
                result.insert(idx, "(");
                result.append(")");
                return result.toString();
            }
            map.put(remainder, result.length());
            remainder *= 10;
            result.append(remainder / den);
            remainder %= den;
        }
        return result.toString();
    }
}
