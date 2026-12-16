package leetcode.stacks_queues.lc_0394_decode_string.java;

// Problem: Decode String
// Approach 1/2: Recursive Decode DFS | Complete Guide | Multiple Languages | Beat 100% ✔️
// Source: https://leetcode.com/problems/decode-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #394 - Decode String (Medium)
 *
 * Given an encoded string, return its decoded string.
 *
 * The encoding rule is: k[encoded_string], where the encoded_string inside the square brackets is being
 * repeated exactly k times. Note that k is guaranteed to be a positive integer.
 *
 * You may assume that the input string is always valid; there are no extra white spaces, square brackets
 * are well-formed, etc. Furthermore, you may assume that the original data does not contain any digits and
 * that digits are only for those repeat numbers, k. For example, there will not be input like 3a or 2[4].
 *
 * The test cases are generated so that the length of the output will never exceed 10^5.
 *
 * Example 1:
 *
 * Input: s = "3[a]2[bc]"
 * Output: "aaabcbc"
 *
 * Example 2:
 *
 * Input: s = "3[a2[c]]"
 * Output: "accaccacc"
 *
 * Example 3:
 *
 * Input: s = "2[abc]3[cd]ef"
 * Output: "abcabccdcdcdef"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 30
 *
 * - s consists of lowercase English letters, digits, and square brackets '[]'.
 *
 * - s is guaranteed to be a valid input.
 *
 * - All the integers in s are in the range [1, 300].
 */
public class Solution0394_DecodeString_Approach1 {
    int i = 0;
    public String decodeString(String s) {
        i = 0;
        return decode(s);
    }
    private String decode(String s) {
        StringBuilder res = new StringBuilder();
        int num = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
                i++;
            } else if (c == '[') {
                i++;
                String inner = decode(s);
                for (int k = 0; k < num; k++) res.append(inner);
                num = 0;
            } else if (c == ']') {
                i++;
                return res.toString();
            } else {
                res.append(c);
                i++;
            }
        }
        return res.toString();
    }
}
