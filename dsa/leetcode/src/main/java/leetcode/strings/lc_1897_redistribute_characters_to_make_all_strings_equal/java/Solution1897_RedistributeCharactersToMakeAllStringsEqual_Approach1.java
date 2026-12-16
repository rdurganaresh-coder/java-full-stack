package leetcode.strings.lc_1897_redistribute_characters_to_make_all_strings_equal.java;

// Problem: Redistribute Characters to Make All Strings Equal
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/redistribute-characters-to-make-all-strings-equal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1897 - Redistribute Characters to Make All Strings Equal (Easy)
 *
 * You are given an array of strings words (0-indexed).
 *
 * In one operation, pick two distinct indices i and j, where words[i] is a non-empty string, and move any
 * character from words[i] to any position in words[j].
 *
 * Return true if you can make every string in words equal using any number of operations, and false otherwise.
 *
 * Example 1:
 *
 * Input: words = ["abc","aabc","bc"]
 * Output: true
 * Explanation: Move the first 'a' in words[1] to the front of words[2],
 * to make words[1] = "abc" and words[2] = "abc".
 * All the strings are now equal to "abc", so return true.
 *
 * Example 2:
 *
 * Input: words = ["ab","a"]
 * Output: false
 * Explanation: It is impossible to make all the strings equal using the operation.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 100
 *
 * - 1 <= words[i].length <= 100
 *
 * - words[i] consists of lowercase English letters.
 */
public class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1 {
    public boolean makeEqual(String[] words) {
        Map<Character, Integer> counts = new HashMap();
        for (String word : words) {
            for (char c : word.toCharArray()) {
                counts.put(c, counts.getOrDefault(c, 0) + 1);
            }
        }
        
        int n = words.length;
        for (Character c : counts.keySet()) {
            int val = counts.get(c);
            if (val % n != 0) {
                return false;
            }
        }
        
        return true;
    }
}
