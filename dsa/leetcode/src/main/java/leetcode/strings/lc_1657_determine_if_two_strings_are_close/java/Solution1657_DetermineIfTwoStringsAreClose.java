package leetcode.strings.lc_1657_determine_if_two_strings_are_close.java;

// Problem: Determine if Two Strings Are Close
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/determine-if-two-strings-are-close/

import java.util.*;

/*-------------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
-------------------------------*/

/**
 * [PROBLEM STATEMENT]
 * #1657 - Determine if Two Strings Are Close (Medium)
 *
 * Two strings are considered close if you can attain one from the other using the following operations:
 *
 * - Operation 1: Swap any two existing characters.
 *
 * - For example, abcde -> aecdb
 *
 * - Operation 2: Transform every occurrence of one existing character into another existing character, and
 * do the same with the other character.
 *
 * - For example, aacabb -> bbcbaa (all a's turn into b's, and all b's turn into a's)
 *
 * You can use the operations on either string as many times as necessary.
 *
 * Given two strings, word1 and word2, return true if word1 and word2 are close, and false otherwise.
 *
 * Example 1:
 *
 * Input: word1 = "abc", word2 = "bca"
 * Output: true
 * Explanation: You can attain word2 from word1 in 2 operations.
 * Apply Operation 1: "abc" -> "acb"
 * Apply Operation 1: "acb" -> "bca"
 *
 * Example 2:
 *
 * Input: word1 = "a", word2 = "aa"
 * Output: false
 * Explanation: It is impossible to attain word2 from word1, or vice versa, in any number of operations.
 *
 * Example 3:
 *
 * Input: word1 = "cabbba", word2 = "abbccc"
 * Output: true
 * Explanation: You can attain word2 from word1 in 3 operations.
 * Apply Operation 1: "cabbba" -> "caabbb"
 * Apply Operation 2: "caabbb" -> "baaccc"
 * Apply Operation 2: "baaccc" -> "abbccc"
 *
 * Constraints:
 *
 * - 1 <= word1.length, word2.length <= 10^5
 *
 * - word1 and word2 contain only lowercase English letters.
 */
public class Solution1657_DetermineIfTwoStringsAreClose {
    public boolean closeStrings(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        }

        Map<Character, Integer> freqMap1 = new HashMap<>();
        Map<Character, Integer> freqMap2 = new HashMap<>();
        for (char ch : word1.toCharArray()) {
            freqMap1.put(ch, freqMap1.getOrDefault(ch, 0) + 1);
        }
        for (char ch : word2.toCharArray()) {
            freqMap2.put(ch, freqMap2.getOrDefault(ch, 0) + 1);
        }
        if (!freqMap1.keySet().equals(freqMap2.keySet())) {
            return false;
        }

        Map<Integer, Integer> freqCount1 = new HashMap<>();
        Map<Integer, Integer> freqCount2 = new HashMap<>();
        for (int freq : freqMap1.values()) {
            freqCount1.put(freq, freqCount1.getOrDefault(freq, 0) + 1);
        }
        for (int freq : freqMap2.values()) {
            freqCount2.put(freq, freqCount2.getOrDefault(freq, 0) + 1);
        }

        return freqCount1.equals(freqCount2);
    }
}
