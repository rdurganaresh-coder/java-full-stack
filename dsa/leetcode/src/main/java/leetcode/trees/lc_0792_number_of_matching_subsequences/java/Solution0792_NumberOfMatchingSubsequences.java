package leetcode.trees.lc_0792_number_of_matching_subsequences.java;

// Problem: Number of Matching Subsequences
// Approach 1/1: 🚀 Fast Match Tracker: Count Matching Subsequences in One Pass!
// Source: https://leetcode.com/problems/number-of-matching-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #792 - Number of Matching Subsequences (Medium)
 *
 * Given a string s and an array of strings words, return the number of words[i] that is a subsequence of s.
 *
 * A subsequence of a string is a new string generated from the original string with some characters (can be
 * none) deleted without changing the relative order of the remaining characters.
 *
 * - For example, "ace" is a subsequence of "abcde".
 *
 * Example 1:
 *
 * Input: s = "abcde", words = ["a","bb","acd","ace"]
 * Output: 3
 * Explanation: There are three strings in words that are a subsequence of s: "a", "acd", "ace".
 *
 * Example 2:
 *
 * Input: s = "dsahjpjauf", words = ["ahjpjau","ja","ahbwzgqnuk","tnmlanowax"]
 * Output: 2
 *
 * Constraints:
 *
 * - 1 <= s.length <= 5 * 10^4
 *
 * - 1 <= words.length <= 5000
 *
 * - 1 <= words[i].length <= 50
 *
 * - s and words[i] consist of only lowercase English letters.
 */
public class Solution0792_NumberOfMatchingSubsequences {
    public int numMatchingSubseq(String s, String[] words) {
        Map<Character, Queue<Pair<String, Integer>>> buckets = new HashMap<>();
        for (char ch = 'a'; ch <= 'z'; ch++)
            buckets.put(ch, new LinkedList<>());

        for (String word : words)
            buckets.get(word.charAt(0)).offer(new Pair<>(word, 0));

        int count = 0;
        for (char c : s.toCharArray()) {
            Queue<Pair<String, Integer>> queue = buckets.get(c);
            int size = queue.size();
            while (size-- > 0) {
                Pair<String, Integer> pair = queue.poll();
                String word = pair.getKey();
                int idx = pair.getValue() + 1;
                if (idx == word.length()) count++;
                else buckets.get(word.charAt(idx)).offer(new Pair<>(word, idx));
            }
        }

        return count;
    }
}
