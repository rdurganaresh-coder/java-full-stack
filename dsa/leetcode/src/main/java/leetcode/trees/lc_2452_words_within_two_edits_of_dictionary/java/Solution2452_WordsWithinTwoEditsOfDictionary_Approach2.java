package leetcode.trees.lc_2452_words_within_two_edits_of_dictionary.java;

// Problem: Words Within Two Edits of Dictionary
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/words-within-two-edits-of-dictionary/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2452 - Words Within Two Edits of Dictionary (Medium)
 *
 * You are given two string arrays, queries and dictionary. All words in each array comprise of lowercase
 * English letters and have the same length.
 *
 * In one edit you can take a word from queries, and change any letter in it to any other letter. Find all
 * words from queries that, after a maximum of two edits, equal some word from dictionary.
 *
 * Return a list of all words from queries, that match with some word from dictionary after a maximum of two
 * edits. Return the words in the same order they appear in queries.
 *
 * Example 1:
 *
 * Input: queries = ["word","note","ants","wood"], dictionary = ["wood","joke","moat"]
 * Output: ["word","note","wood"]
 * Explanation:
 * - Changing the 'r' in "word" to 'o' allows it to equal the dictionary word "wood".
 * - Changing the 'n' to 'j' and the 't' to 'k' in "note" changes it to "joke".
 * - It would take more than 2 edits for "ants" to equal a dictionary word.
 * - "wood" can remain unchanged (0 edits) and match the corresponding dictionary word.
 * Thus, we return ["word","note","wood"].
 *
 * Example 2:
 *
 * Input: queries = ["yes"], dictionary = ["not"]
 * Output: []
 * Explanation:
 * Applying any two edits to "yes" cannot make it equal to "not". Thus, we return an empty array.
 *
 * Constraints:
 *
 * - 1 <= queries.length, dictionary.length <= 100
 *
 * - n == queries[i].length == dictionary[j].length
 *
 * - 1 <= n <= 100
 *
 * - All queries[i] and dictionary[j] are composed of lowercase English letters.
 */
public class Solution2452_WordsWithinTwoEditsOfDictionary_Approach2 {

    static class TrieNode {

        TrieNode[] child = new TrieNode[26];
        boolean isEnd = false;
    }

    TrieNode root = new TrieNode();

    void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.child[idx] == null) node.child[idx] = new TrieNode();
            node = node.child[idx];
        }
        node.isEnd = true;
    }

    boolean dfs(String word, int i, TrieNode node, int cnt) {
        if (cnt > 2 || node == null) return false;

        if (i == word.length()) return node.isEnd;

        int idx = word.charAt(i) - 'a';

        // no changes made
        if (node.child[idx] != null) {
            if (dfs(word, i + 1, node.child[idx], cnt)) return true;
        }

        // made changes
        if (cnt < 2) {
            for (int c = 0; c < 26; c++) {
                if (c == idx) continue;
                if (node.child[c] != null) {
                    if (dfs(word, i + 1, node.child[c], cnt + 1)) return true;
                }
            }
        }

        return false;
    }

    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        for (String w : dictionary) insert(w);

        List<String> res = new ArrayList<>();
        for (String q : queries) {
            if (dfs(q, 0, root, 0)) {
                res.add(q);
            }
        }
        return res;
    }
}
