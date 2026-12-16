package leetcode.math_bits.lc_1071_greatest_common_divisor_of_strings.java;

// Problem: Greatest Common Divisor of Strings
// Approach 3/3: 【Video】Euclid's algorithm Solution + Bonus Solution without Euclid's algorithm
// Source: https://leetcode.com/problems/greatest-common-divisor-of-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1071 - Greatest Common Divisor of Strings (Easy)
 *
 * For two strings s and t, we say "t divides s" if and only if s = t + t + t + ... + t + t (i.e., t is
 * concatenated with itself one or more times).
 *
 * Given two strings str1 and str2, return the largest string x such that x divides both str1 and str2.
 *
 * Example 1:
 *
 * Input: str1 = "ABCABC", str2 = "ABC"
 *
 * Output: "ABC"
 *
 * Example 2:
 *
 * Input: str1 = "ABABAB", str2 = "ABAB"
 *
 * Output: "AB"
 *
 * Example 3:
 *
 * Input: str1 = "LEET", str2 = "CODE"
 *
 * Output: ""
 *
 * Example 4:
 *
 * Input: str1 = "AAAAAB", str2 = "AAA"
 *
 * Output: ""
 *
 * Constraints:
 *
 * - 1 <= str1.length, str2.length <= 1000
 *
 * - str1 and str2 consist of English uppercase letters.
 */
public class Solution1071_GreatestCommonDivisorOfStrings_Approach3 {
    public String gcdOfStrings(String str1, String str2) {
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        int lenGCD = gcd(str1.length(), str2.length());
        return str1.substring(0, lenGCD);        
    }

    private int gcd(int len1, int len2) {
        while (len2 != 0) {
            int temp = len1 % len2;
            len1 = len2;
            len2 = temp;
        }
        return len1;
    }
}
