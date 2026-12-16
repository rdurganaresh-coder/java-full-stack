package leetcode.strings.lc_2255_count_prefixes_of_a_given_string.java;

// Problem: Count Prefixes of a Given String
// Approach 1/1: Manual Prefix Check and Built-In: 2 Approaches
// Source: https://leetcode.com/problems/count-prefixes-of-a-given-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2255 - Count Prefixes of a Given String (Easy)
 *
 * You are given a string array words and a string s, where words[i] and s comprise only of lowercase
 * English letters.
 *
 * Return the number of strings in words that are a prefix of s.
 *
 * A prefix of a string is a substring that occurs at the beginning of the string. A substring is a
 * contiguous sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: words = ["a","b","c","ab","bc","abc"], s = "abc"
 * Output: 3
 * Explanation:
 * The strings in words which are a prefix of s = "abc" are:
 * "a", "ab", and "abc".
 * Thus the number of strings in words which are a prefix of s is 3.
 *
 * Example 2:
 *
 * Input: words = ["a","a"], s = "aa"
 * Output: 2
 * Explanation:
 * Both of the strings are a prefix of s.
 * Note that the same string can occur multiple times in words, and it should be counted each time.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 1000
 *
 * - 1 <= words[i].length, s.length <= 10
 *
 * - words[i] and s consist of lowercase English letters only.
 */
public class Solution2255_CountPrefixesOfAGivenString {
    public int countPrefixes(String[] words, String s) {
        int r = 0;
        for(String w : words) {
            if(w.length() > s.length()) continue;
            int i = 0;
            while(i < w.length() && s.charAt(i) == w.charAt(i)) i++;
            if(i == w.length()) r++;
        }
        return r;
    }
}
