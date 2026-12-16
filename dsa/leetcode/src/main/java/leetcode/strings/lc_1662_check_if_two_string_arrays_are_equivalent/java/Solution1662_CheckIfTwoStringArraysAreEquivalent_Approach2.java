package leetcode.strings.lc_1662_check_if_two_string_arrays_are_equivalent.java;

// Problem: Check If Two String Arrays are Equivalent
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1662 - Check If Two String Arrays are Equivalent (Easy)
 *
 * Given two string arrays word1 and word2, return true if the two arrays represent the same string, and
 * false otherwise.
 *
 * A string is represented by an array if the array elements concatenated in order forms the string.
 *
 * Example 1:
 *
 * Input: word1 = ["ab", "c"], word2 = ["a", "bc"]
 * Output: true
 * Explanation:
 * word1 represents string "ab" + "c" -> "abc"
 * word2 represents string "a" + "bc" -> "abc"
 * The strings are the same, so return true.
 *
 * Example 2:
 *
 * Input: word1 = ["a", "cb"], word2 = ["ab", "c"]
 * Output: false
 *
 * Example 3:
 *
 * Input: word1  = ["abc", "d", "defg"], word2 = ["abcddefg"]
 * Output: true
 *
 * Constraints:
 *
 * - 1 <= word1.length, word2.length <= 10^3
 *
 * - 1 <= word1[i].length, word2[i].length <= 10^3
 *
 * - 1 <= sum(word1[i].length), sum(word2[i].length) <= 10^3
 *
 * - word1[i] and word2[i] consist of lowercase letters.
 */
public class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2 {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        List<Character> list1 = new ArrayList<>();
        for (String s : word1) {
            for (char c : s.toCharArray()) {
                list1.add(c);
            }
        }
        List<Character> list2 = new ArrayList<>();
        for (String s : word2) {
            for (char c : s.toCharArray()) {
                list2.add(c);
            }
        }
        if (list1.size() != list2.size()) {
            return false;
        }
        int size = list1.size();
        for (int i = 0; i < size; i++) {
            if (list1.get(i) != list2.get(i)) {
                return false;
            }
        }
        return true;
    }
}
