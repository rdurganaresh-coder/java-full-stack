package leetcode.strings.lc_0065_valid_number.java;

// Problem: Valid Number
// Approach 1/1: Best Solution for Arrays, String 🚀 in C++, Python and Java || 100% working
// Source: https://leetcode.com/problems/valid-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #65 - Valid Number (Hard)
 *
 * Given a string s, return whether s is a valid number.
 *
 * For example, all the following are valid numbers: "2", "0089", "-0.1", "+3.14", "4.", "-.9", "2e10",
 * "-90E3", "3e+7", "+6e-1", "53.5e93", "-123.456e789", while the following are not valid numbers: "abc",
 * "1a", "1e", "e3", "99e2.5", "--6", "-+3", "95a54e53".
 *
 * Formally, a valid number is defined using one of the following definitions:
 *
 * - An integer number followed by an optional exponent.
 *
 * - A decimal number followed by an optional exponent.
 *
 * An integer number is defined with an optional sign '-' or '+' followed by digits.
 *
 * A decimal number is defined with an optional sign '-' or '+' followed by one of the following definitions:
 *
 * - Digits followed by a dot '.'.
 *
 * - Digits followed by a dot '.' followed by digits.
 *
 * - A dot '.' followed by digits.
 *
 * An exponent is defined with an exponent notation 'e' or 'E' followed by an integer number.
 *
 * The digits are defined as one or more digits.
 *
 * Example 1:
 *
 * Input: s = "0"
 *
 * Output: true
 *
 * Example 2:
 *
 * Input: s = "e"
 *
 * Output: false
 *
 * Example 3:
 *
 * Input: s = "."
 *
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= s.length <= 20
 *
 * - s consists of only English letters (both uppercase and lowercase), digits (0-9), plus '+', minus '-',
 * or dot '.'.
 */
public class Solution0065_ValidNumber {
    public boolean isNumber(String s) {
        boolean isdot = false, ise = false, nums = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) nums = true;
            else if (c == '+' || c == '-') {
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') return false;
            } 
            else if (c == 'e' || c == 'E') {
                if (ise || !nums) return false;
                ise = true;
                nums = false;
            } 
            else if (c == '.') {
                if (isdot || ise) return false;
                isdot = true;
            } 
            else return false;
        }
        return nums;
    }
}
