package leetcode.strings.lc_1796_second_largest_digit_in_a_string.java;

// Problem: Second Largest Digit in a String
// Approach 1/1: ✅✅✅BEATS 100% RUNTIME⌛ & MEMORY🧠 | VERY EASY SOLUTION WITH EXPLANATION | (C++/Py3/java/JS)💌
// Source: https://leetcode.com/problems/second-largest-digit-in-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1796 - Second Largest Digit in a String (Easy)
 *
 * Given an alphanumeric string s, return the second largest numerical digit that appears in s, or -1 if it
 * does not exist.
 *
 * An alphanumeric string is a string consisting of lowercase English letters and digits.
 *
 * Example 1:
 *
 * Input: s = "dfa12321afd"
 * Output: 2
 * Explanation: The digits that appear in s are [1, 2, 3]. The second largest digit is 2.
 *
 * Example 2:
 *
 * Input: s = "abc1111"
 * Output: -1
 * Explanation: The digits that appear in s are [1]. There is no second largest digit.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 500
 *
 * - s consists of only lowercase English letters and digits.
 */
public class Solution1796_SecondLargestDigitInAString {
    public int secondHighest(String s) {
        int count = 1;
        for (char c = '9'; c >= '0'; c--) {
            if (s.indexOf(c) != -1) {
                if (count-- <= 0) {
                    return c - '0';
                }
            }
        }
        return -1;
    }
}
