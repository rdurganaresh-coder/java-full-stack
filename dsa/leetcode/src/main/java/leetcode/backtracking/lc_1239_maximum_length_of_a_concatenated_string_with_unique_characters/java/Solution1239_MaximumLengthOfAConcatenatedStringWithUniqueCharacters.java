package leetcode.backtracking.lc_1239_maximum_length_of_a_concatenated_string_with_unique_characters.java;

// Problem: Maximum Length of a Concatenated String with Unique Characters
// Approach 1/1: Backtracking With a Letter Mask | C++ Java Python JS
// Source: https://leetcode.com/problems/maximum-length-of-a-concatenated-string-with-unique-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1239 - Maximum Length of a Concatenated String with Unique Characters (Medium)
 *
 * You are given an array of strings arr. A string s is formed by the concatenation of a subsequence of arr
 * that has unique characters.
 *
 * Return the maximum possible length of s.
 *
 * A subsequence is an array that can be derived from another array by deleting some or no elements without
 * changing the order of the remaining elements.
 *
 * Example 1:
 *
 * Input: arr = ["un","iq","ue"]
 * Output: 4
 * Explanation: All the valid concatenations are:
 * - ""
 * - "un"
 * - "iq"
 * - "ue"
 * - "uniq" ("un" + "iq")
 * - "ique" ("iq" + "ue")
 * Maximum length is 4.
 *
 * Example 2:
 *
 * Input: arr = ["cha","r","act","ers"]
 * Output: 6
 * Explanation: Possible longest valid concatenations are "chaers" ("cha" + "ers") and "acters" ("act" + "ers").
 *
 * Example 3:
 *
 * Input: arr = ["abcdefghijklmnopqrstuvwxyz"]
 * Output: 26
 * Explanation: The only string in arr has all 26 characters.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 16
 *
 * - 1 <= arr[i].length <= 26
 *
 * - arr[i] contains only lowercase English letters.
 */
public class Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters {
    public int maxLength(List<String> arr) {
        List<String> arr1 = new ArrayList<>();
        for (String s : arr) {
            if (isUniqueString(s)) arr1.add(s);
        }
        int[] cache = new int[26];
        return solve(0, cache, arr1);
    }

    private boolean isUniqueString(String s) {
        Set<Character> seen = new HashSet<>();
        for (char ch : s.toCharArray()) {
            if (!seen.add(ch)) return false;
        }
        return true;
    }

    private boolean isUnique(int[] cache, String s) {
        for (char ch : s.toCharArray()) {
            if (cache[ch - 'a'] == 1) return false;
        }
        return true;
    }

    private int solve(int i, int[] cache, List<String> arr) {
        if (i == arr.size()) return 0;
        int nonPick = solve(i + 1, cache, arr);
        if (isUnique(cache, arr.get(i))) {
            for (char ch : arr.get(i).toCharArray()) cache[ch - 'a'] = 1;
            int x = arr.get(i).length() + solve(i + 1, cache, arr);
            nonPick = Math.max(x, nonPick);
            for (char ch : arr.get(i).toCharArray()) cache[ch - 'a'] = 0;
        }
        return nonPick;
    }
}
