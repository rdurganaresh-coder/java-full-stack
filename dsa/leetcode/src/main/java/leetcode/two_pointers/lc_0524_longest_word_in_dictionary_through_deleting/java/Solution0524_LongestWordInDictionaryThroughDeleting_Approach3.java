package leetcode.two_pointers.lc_0524_longest_word_in_dictionary_through_deleting.java;

// Problem: Longest Word in Dictionary through Deleting
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/longest-word-in-dictionary-through-deleting/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #524 - Longest Word in Dictionary through Deleting (Medium)
 *
 * Given a string s and a string array dictionary, return the longest string in the dictionary that can be
 * formed by deleting some of the given string characters. If there is more than one possible result, return
 * the longest word with the smallest lexicographical order. If there is no possible result, return the
 * empty string.
 *
 * Example 1:
 *
 * Input: s = "abpcplea", dictionary = ["ale","apple","monkey","plea"]
 * Output: "apple"
 *
 * Example 2:
 *
 * Input: s = "abpcplea", dictionary = ["a","b","c"]
 * Output: "a"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - 1 <= dictionary.length <= 1000
 *
 * - 1 <= dictionary[i].length <= 1000
 *
 * - s and dictionary[i] consist of lowercase English letters.
 */
public class Solution0524_LongestWordInDictionaryThroughDeleting_Approach3 {
    public boolean isSubsequence(String x, String y) {
        int j = 0;
        for (int i = 0; i < y.length() && j < x.length(); i++)
            if (x.charAt(j) == y.charAt(i))
                j++;
        return j == x.length();
    }
    public String findLongestWord(String s, List < String > d) {
        Collections.sort(d, new Comparator < String > () {
            public int compare(String s1, String s2) {
                return s2.length() != s1.length() ? s2.length() - s1.length() : s1.compareTo(s2);
            }
        });
        for (String str: d) {
            if (isSubsequence(str, s))
                return str;
        }
        return "";
    }
}
