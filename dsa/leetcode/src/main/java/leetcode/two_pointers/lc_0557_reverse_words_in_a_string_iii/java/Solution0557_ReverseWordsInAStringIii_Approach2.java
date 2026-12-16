package leetcode.two_pointers.lc_0557_reverse_words_in_a_string_iii.java;

// Problem: Reverse Words in a String III
// Approach 2/3: Official Editorial #2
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
public class Solution0557_ReverseWordsInAStringIii_Approach2 {

    public String reverseWords(String s) {
        int lastSpaceIndex = -1;
        char[] chArray = s.toCharArray();
        int len = s.length();
        for (int strIndex = 0; strIndex <= len; strIndex++) {
            if (strIndex == len || chArray[strIndex] == ' ') {
                int startIndex = lastSpaceIndex + 1;
                int endIndex = strIndex - 1;
                while (startIndex < endIndex) {
                    char temp = chArray[startIndex];
                    chArray[startIndex] = chArray[endIndex];
                    chArray[endIndex] = temp;
                    startIndex++;
                    endIndex--;
                }
                lastSpaceIndex = strIndex;
            }
        }
        return new String(chArray);
    }

}
