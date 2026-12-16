package leetcode.strings.lc_0984_string_without_aaa_or_bbb.java;

// Problem: String Without AAA or BBB
// Approach 3/3: Java Solution
// Source: https://leetcode.com/problems/string-without-aaa-or-bbb/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #984 - String Without AAA or BBB (Medium)
 *
 * Given two integers a and b, return any string s such that:
 *
 * - s has length a + b and contains exactly a 'a' letters, and exactly b 'b' letters,
 *
 * - The substring 'aaa' does not occur in s, and
 *
 * - The substring 'bbb' does not occur in s.
 *
 * Example 1:
 *
 * Input: a = 1, b = 2
 * Output: "abb"
 * Explanation: "abb", "bab" and "bba" are all correct answers.
 *
 * Example 2:
 *
 * Input: a = 4, b = 1
 * Output: "aabaa"
 *
 * Constraints:
 *
 * - 0 <= a, b <= 100
 *
 * - It is guaranteed such an s exists for the given a and b.
 */
public class Solution0984_StringWithoutAaaOrBbb_Approach3 {
    public String strWithout3a3b(int a, int b) {
        StringBuilder sb = new StringBuilder();
        
        while (a > 0 || b > 0) {
            if ((sb.length() >= 2 && sb.charAt(sb.length() - 1) == 'a' && sb.charAt(sb.length() - 2) == 'a')) {
                // Cannot add more 'a', must add 'b'
                sb.append('b');
                b--;
            } else if ((sb.length() >= 2 && sb.charAt(sb.length() - 1) == 'b' && sb.charAt(sb.length() - 2) == 'b')) {
                // Cannot add more 'b', must add 'a'
                sb.append('a');
                a--;
            } else if (a > b) {
                // Prefer to add the character with more remaining count
                sb.append('a');
                a--;
            } else {
                sb.append('b');
                b--;
            }
        }
        
        return sb.toString();
    }
}
