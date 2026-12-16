package leetcode.dp.lc_1888_minimum_number_of_flips_to_make_the_binary_string_alternating.java;

// Problem: Minimum Number of Flips to Make the Binary String Alternating
// Approach 3/3: No Prefix Sums, No Arrays, Just Sliding Window with Const Space, 0 ms and Double 100%
// Source: https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1888 - Minimum Number of Flips to Make the Binary String Alternating (Medium)
 *
 * You are given a binary string s. You are allowed to perform two types of operations on the string in any
 * sequence:
 *
 * - Type-1: Remove the character at the start of the string s and append it to the end of the string.
 *
 * - Type-2: Pick any character in s and flip its value, i.e., if its value is '0' it becomes '1' and vice-versa.
 *
 * Return the minimum number of type-2 operations you need to perform such that s becomes alternating.
 *
 * The string is called alternating if no two adjacent characters are equal.
 *
 * - For example, the strings "010" and "1010" are alternating, while the string "0100" is not.
 *
 * Example 1:
 *
 * Input: s = "111000"
 * Output: 2
 * Explanation: Use the first operation two times to make s = "100011".
 * Then, use the second operation on the third and sixth elements to make s = "101010".
 *
 * Example 2:
 *
 * Input: s = "010"
 * Output: 0
 * Explanation: The string is already alternating.
 *
 * Example 3:
 *
 * Input: s = "1110"
 * Output: 1
 * Explanation: Use the second operation on the second element to make s = "1010".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s[i] is either '0' or '1'.
 */
public class Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3 {
    public static int minFlips(String s) {
        final int n = s.length();
        int p = 0, k = 0;
        for (int i = 0; i < n; i++) {
            final char c = s.charAt(i);
            k += p ^ c & 1;
            p ^= 1;
        }
        int r = Math.min(k, n - k);
        if ((n & 1) != 0) {
            p = 0;
            for (int i = 0; i + 1 < n; i++) {
                final char c = s.charAt(i);
                k += (p ^ c & 1 ^ 1) - (p ^ c & 1);
                p ^= 1;
                r = Math.min(r, Math.min(k, n - k));
            }
        }
        return r;
    }
}
