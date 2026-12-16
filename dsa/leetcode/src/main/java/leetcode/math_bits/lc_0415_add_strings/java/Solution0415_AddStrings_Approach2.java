package leetcode.math_bits.lc_0415_add_strings.java;

// Problem: Add Strings
// Approach 2/2: 💯✅BEST SOLUTION🗝️| BEATS 100% 🍨| (C++/Java/Python/Javascript)
// Source: https://leetcode.com/problems/add-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #415 - Add Strings (Easy)
 *
 * Given two non-negative integers, num1 and num2 represented as string, return the sum of num1 and num2 as
 * a string.
 *
 * You must solve the problem without using any built-in library for handling large integers (such as
 * BigInteger). You must also not convert the inputs to integers directly.
 *
 * Example 1:
 *
 * Input: num1 = "11", num2 = "123"
 * Output: "134"
 *
 * Example 2:
 *
 * Input: num1 = "456", num2 = "77"
 * Output: "533"
 *
 * Example 3:
 *
 * Input: num1 = "0", num2 = "0"
 * Output: "0"
 *
 * Constraints:
 *
 * - 1 <= num1.length, num2.length <= 10^4
 *
 * - num1 and num2 consist of only digits.
 *
 * - num1 and num2 don't have any leading zeros except for the zero itself.
 */
public class Solution0415_AddStrings_Approach2 {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1, j = num2.length() - 1;
        int carry = 0;
        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry != 0) {
            int digit1 = i >= 0 ? num1.charAt(i) - '0' : 0;
            int digit2 = j >= 0 ? num2.charAt(j) - '0' : 0;

            int total = digit1 + digit2 + carry;
            carry = total / 10;

            result.append(total % 10);

            i--;
            j--;
        }

        return result.reverse().toString();
    }
}
