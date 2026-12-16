package leetcode.trees.lc_2416_sum_of_prefix_scores_of_strings.java;

// Problem: Sum of Prefix Scores of Strings
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/sum-of-prefix-scores-of-strings/

import java.util.*;

class TrieNode {

    TrieNode[] next = new TrieNode[26];
    int cnt = 0;
}

/**
 * [PROBLEM STATEMENT]
 * #2416 - Sum of Prefix Scores of Strings (Hard)
 *
 * You are given an array words of size n consisting of non-empty strings.
 *
 * We define the score of a string term as the number of strings words[i] such that term is a prefix of words[i].
 *
 * - For example, if words = ["a", "ab", "abc", "cab"], then the score of "ab" is 2, since "ab" is a prefix
 * of both "ab" and "abc".
 *
 * Return an array answer of size n where answer[i] is the sum of scores of every non-empty prefix of words[i].
 *
 * Note that a string is considered as a prefix of itself.
 *
 * Example 1:
 *
 * Input: words = ["abc","ab","bc","b"]
 * Output: [5,4,3,2]
 * Explanation: The answer for each string is the following:
 * - "abc" has 3 prefixes: "a", "ab", and "abc".
 * - There are 2 strings with the prefix "a", 2 strings with the prefix "ab", and 1 string with the prefix "abc".
 * The total is answer[0] = 2 + 2 + 1 = 5.
 * - "ab" has 2 prefixes: "a" and "ab".
 * - There are 2 strings with the prefix "a", and 2 strings with the prefix "ab".
 * The total is answer[1] = 2 + 2 = 4.
 * - "bc" has 2 prefixes: "b" and "bc".
 * - There are 2 strings with the prefix "b", and 1 string with the prefix "bc".
 * The total is answer[2] = 2 + 1 = 3.
 * - "b" has 1 prefix: "b".
 * - There are 2 strings with the prefix "b".
 * The total is answer[3] = 2.
 *
 * Example 2:
 *
 * Input: words = ["abcd"]
 * Output: [4]
 * Explanation:
 * "abcd" has 4 prefixes: "a", "ab", "abc", and "abcd".
 * Each prefix has a score of one, so the total is answer[0] = 1 + 1 + 1 + 1 = 4.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 1000
 *
 * - 1 <= words[i].length <= 1000
 *
 * - words[i] consists of lowercase English letters.
 */
public class Solution2416_SumOfPrefixScoresOfStrings {

    // Initialize the root node of the trie.
    TrieNode root = new TrieNode();

    // Insert function for the word.
    void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            // If new prefix, create a new trie node.
            if (node.next[c - 'a'] == null) {
                node.next[c - 'a'] = new TrieNode();
            }
            // Increment the count of the current prefix.
            node.next[c - 'a'].cnt++;
            node = node.next[c - 'a'];
        }
    }

    // Calculate the prefix count using this function.
    int count(String s) {
        TrieNode node = root;
        int ans = 0;
        // The ans would store the total sum of counts.
        for (char c : s.toCharArray()) {
            ans += node.next[c - 'a'].cnt;
            node = node.next[c - 'a'];
        }
        return ans;
    }

    public int[] sumPrefixScores(String[] words) {
        int N = words.length;
        // Insert words in trie.
        for (int i = 0; i < N; i++) {
            insert(words[i]);
        }
        int[] scores = new int[N];
        for (int i = 0; i < N; i++) {
            // Get the count of all prefixes of given string.
            scores[i] = count(words[i]);
        }
        return scores;
    }
}
