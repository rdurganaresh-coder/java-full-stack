package leetcode.two_pointers.lc_0524_longest_word_in_dictionary_through_deleting.java;

// Problem: Longest Word in Dictionary through Deleting
// Approach 1/3: Official Editorial #1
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
public class Solution0524_LongestWordInDictionaryThroughDeleting_Approach1 {
    public String findLongestWord(String s, List < String > d) {
        HashSet < String > set = new HashSet < > (d);
        List < String > l = new ArrayList < > ();
        generate(s, "", 0, l);
        String max_str = "";
        for (String str: l) {
            if (set.contains(str))
                if (str.length() > max_str.length() || (str.length() == max_str.length() && str.compareTo(max_str) < 0))
                    max_str = str;
        }
        return max_str;
    }
    public void generate(String s, String str, int i, List < String > l) {
        if (i == s.length())
            l.add(str);
        else {
            generate(s, str + s.charAt(i), i + 1, l);
            generate(s, str, i + 1, l);
        }
    }
}
