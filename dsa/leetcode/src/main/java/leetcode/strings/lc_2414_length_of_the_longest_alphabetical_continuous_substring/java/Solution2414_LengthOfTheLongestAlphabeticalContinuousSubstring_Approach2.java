package leetcode.strings.lc_2414_length_of_the_longest_alphabetical_continuous_substring.java;

// Problem: Length of the Longest Alphabetical Continuous Substring
// Approach 2/2: 2414. Length of the Longest Alphabetical Continuous Substring
// Source: https://leetcode.com/problems/length-of-the-longest-alphabetical-continuous-substring/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2414 - Length of the Longest Alphabetical Continuous Substring (Medium)
 *
 * An alphabetical continuous string is a string consisting of consecutive letters in the alphabet. In other
 * words, it is any substring of the string "abcdefghijklmnopqrstuvwxyz".
 *
 * - For example, "abc" is an alphabetical continuous string, while "acb" and "za" are not.
 *
 * Given a string s consisting of lowercase letters only, return the length of the longest alphabetical
 * continuous substring.
 *
 * Example 1:
 *
 * Input: s = "abacaba"
 * Output: 2
 * Explanation: There are 4 distinct continuous substrings: "a", "b", "c" and "ab".
 * "ab" is the longest continuous substring.
 *
 * Example 2:
 *
 * Input: s = "abcde"
 * Output: 5
 * Explanation: "abcde" is the longest continuous substring.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of only English lowercase letters.
 */
public class Solution2414_LengthOfTheLongestAlphabeticalContinuousSubstring_Approach2 {
    public int longestContinuousSubstring(String s) {
        int longestString = 1;
        int subLen = 1;
        for(int i = 0; i < s.length() - 1; i++){
            char char1 = s.charAt(i);
            char char2 = s.charAt(i+1);
            if(char1 == char2 - 1){
                subLen++;
                longestString = Math.max(longestString, subLen);
            } else {
                subLen = 1;
            }
        }
        return longestString;
    }
}
