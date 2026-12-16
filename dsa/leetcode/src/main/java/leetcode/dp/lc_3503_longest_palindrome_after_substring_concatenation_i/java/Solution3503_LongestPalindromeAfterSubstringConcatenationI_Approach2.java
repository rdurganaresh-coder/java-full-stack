package leetcode.dp.lc_3503_longest_palindrome_after_substring_concatenation_i.java;

// Problem: Longest Palindrome After Substring Concatenation I
// Approach 2/3: Simple Soluiton
// Source: https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3503 - Longest Palindrome After Substring Concatenation I (Medium)
 *
 * You are given two strings, s and t.
 *
 * You can create a new string by selecting a substring from s (possibly empty) and a substring from t
 * (possibly empty), then concatenating them in order.
 *
 * Return the length of the longest palindrome that can be formed this way.
 *
 * Example 1:
 *
 * Input: s = "a", t = "a"
 *
 * Output: 2
 *
 * Explanation:
 *
 * Concatenating "a" from s and "a" from t results in "aa", which is a palindrome of length 2.
 *
 * Example 2:
 *
 * Input: s = "abc", t = "def"
 *
 * Output: 1
 *
 * Explanation:
 *
 * Since all characters are different, the longest palindrome is any single character, so the answer is 1.
 *
 * Example 3:
 *
 * Input: s = "b", t = "aaaa"
 *
 * Output: 4
 *
 * Explanation:
 *
 * Selecting "aaaa" from t is the longest palindrome, so the answer is 4.
 *
 * Example 4:
 *
 * Input: s = "abcde", t = "ecdba"
 *
 * Output: 5
 *
 * Explanation:
 *
 * Concatenating "abc" from s and "ba" from t results in "abcba", which is a palindrome of length 5.
 *
 * Constraints:
 *
 * - 1 <= s.length, t.length <= 30
 *
 * - s and t consist of lowercase English letters.
 */
public class Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2 {
    public int longestPalindrome(String s, String t) {
        List<String> list1 = new ArrayList<>();
        List<String> list2 = new ArrayList<>();
        fun(s, list1);
        fun(t, list2);
        String sb = "";
        for(int i = 0; i < list1.size(); i++) {
            for(int j = 0; j < list2.size(); j++) {
                String s1 = list1.get(i);
                String s2 = list2.get(j);
                String k = s1 + s2;
                if(isPali(s1) && sb.length() < s1.length()) sb = s1;
                if(isPali(s2) && sb.length() < s2.length()) sb = s2;
                if(isPali(k) && sb.length() < k.length()) sb = k;
            }
        }
        return sb.length();
    }
    static boolean isPali(String s) {
        int start = 0;
        int end = s.length() - 1;
        while(start < end) {
            if(s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    static void fun(String s, List<String> list) {
        for(int i = 0; i < s.length(); i++) {
            StringBuilder sb = new StringBuilder();
            for(int j = i; j < s.length(); j++) {
                sb.append(s.charAt(j));
                list.add(sb.toString());
            }
        }
    }
}
