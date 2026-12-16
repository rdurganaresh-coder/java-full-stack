package leetcode.strings.lc_2384_largest_palindromic_number.java;

// Problem: Largest Palindromic Number
// Approach 1/1: 💥 Build the biggest palindrome using high digits first — mirror it smartly! 🔁🔥
// Source: https://leetcode.com/problems/largest-palindromic-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2384 - Largest Palindromic Number (Medium)
 *
 * You are given a string num consisting of digits only.
 *
 * Return the largest palindromic integer (in the form of a string) that can be formed using digits taken
 * from num. It should not contain leading zeroes.
 *
 * Notes:
 *
 * - You do not need to use all the digits of num, but you must use at least one digit.
 *
 * - The digits can be reordered.
 *
 * Example 1:
 *
 * Input: num = "444947137"
 * Output: "7449447"
 * Explanation:
 * Use the digits "4449477" from "444947137" to form the palindromic integer "7449447".
 * It can be shown that "7449447" is the largest palindromic integer that can be formed.
 *
 * Example 2:
 *
 * Input: num = "00009"
 * Output: "9"
 * Explanation:
 * It can be shown that "9" is the largest palindromic integer that can be formed.
 * Note that the integer returned should not contain leading zeroes.
 *
 * Constraints:
 *
 * - 1 <= num.length <= 10^5
 *
 * - num consists of digits.
 */
public class Solution2384_LargestPalindromicNumber {
    public String largestPalindromic(String num) {
        TreeMap<Character, Integer> map = new TreeMap<>(Collections.reverseOrder());
        for (char c : num.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        StringBuilder sb = new StringBuilder();
        boolean b = false;
        char c = '0';
        for (char k : map.keySet()) { 
            int freq = map.get(k);
            if (freq % 2 == 0) {
                for (int i = 0; i < freq / 2; i++) {
                    if (sb.length() > 0 || k != '0')
                        sb.append(k);
                }
            } else {
                for (int i = 0; i < freq / 2; i++) {
                    if (sb.length() > 0 || k != '0')
                        sb.append(k);
                }
                if (!b || k > c) { 
                    c = k;
                }
                b = true;
            }
        }
        String s = sb.toString();
        StringBuilder result = new StringBuilder(s);
        if (b) result.append(c);
        result.append(new StringBuilder(s).reverse());
        return result.length() == 0 ? "0" : result.toString();
    }
}
