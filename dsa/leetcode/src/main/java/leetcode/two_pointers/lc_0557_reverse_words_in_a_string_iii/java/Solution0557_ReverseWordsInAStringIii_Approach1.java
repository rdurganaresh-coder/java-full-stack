package leetcode.two_pointers.lc_0557_reverse_words_in_a_string_iii.java;

// Problem: Reverse Words in a String III
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/reverse-words-in-a-string-iii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #557 - Reverse Words in a String III (Easy)
 *
 * Given a string s, reverse the order of characters in each word within a sentence while still preserving
 * whitespace and initial word order.
 *
 * Example 1:
 *
 * Input: s = "Let's take LeetCode contest"
 * Output: "s'teL ekat edoCteeL tsetnoc"
 *
 * Example 2:
 *
 * Input: s = "Mr Ding"
 * Output: "rM gniD"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 5 * 10^4
 *
 * - s contains printable ASCII characters.
 *
 * - s does not contain any leading or trailing spaces.
 *
 * - There is at least one word in s.
 *
 * - All the words in s are separated by a single space.
 */
public class Solution0557_ReverseWordsInAStringIii_Approach1 {

    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();
        int lastSpaceIndex = -1;
        for (int strIndex = 0; strIndex < s.length(); strIndex++) {
            if ((strIndex == s.length() - 1) || s.charAt(strIndex) == ' ') {
                int reverseStrIndex = (strIndex == s.length() - 1) ? strIndex : strIndex - 1;
                for (; reverseStrIndex > lastSpaceIndex; reverseStrIndex--) {
                    result.append(s.charAt(reverseStrIndex));
                }
                if (strIndex != s.length() - 1) {
                    result.append(' ');
                }
                lastSpaceIndex = strIndex;
            }
        }
        return new String(result);
    }
}
