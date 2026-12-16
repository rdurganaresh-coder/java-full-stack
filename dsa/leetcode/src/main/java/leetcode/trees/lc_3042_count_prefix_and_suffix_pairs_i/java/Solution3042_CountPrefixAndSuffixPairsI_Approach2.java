package leetcode.trees.lc_3042_count_prefix_and_suffix_pairs_i.java;

// Problem: Count Prefix and Suffix Pairs I
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/count-prefix-and-suffix-pairs-i/

import java.util.*;

class Node {

    private Node[] links = new Node[26];

    // Check if the character is present in the current node
    public boolean contains(char c) {
        return links[c - 'a'] != null;
    }

    // Insert a new node for the character
    public void put(char c, Node node) {
        links[c - 'a'] = node;
    }

    // Get the next node for the character
    public Node next(char c) {
        return links[c - 'a'];
    }
}

class Trie {

    private Node root;

    public Trie() {
        root = new Node();
    }

    // Insert a word into the Trie
    public void insert(String word) {
        Node node = root;
        for (char c : word.toCharArray()) {
            if (!node.contains(c)) {
                node.put(c, new Node());
            }
            node = node.next(c);
        }
    }

    // Check if the Trie contains a given prefix
    public boolean startsWith(String prefix) {
        Node node = root;
        for (char c : prefix.toCharArray()) {
            if (!node.contains(c)) {
                return false;
            }
            node = node.next(c);
        }
        return true;
    }
}

/**
 * [PROBLEM STATEMENT]
 * #3042 - Count Prefix and Suffix Pairs I (Easy)
 *
 * You are given a 0-indexed string array words.
 *
 * Let's define a boolean function isPrefixAndSuffix that takes two strings, str1 and str2:
 *
 * - isPrefixAndSuffix(str1, str2) returns true if str1 is both a prefix and a suffix of str2, and false
 * otherwise.
 *
 * For example, isPrefixAndSuffix("aba", "ababa") is true because "aba" is a prefix of "ababa" and also a
 * suffix, but isPrefixAndSuffix("abc", "abcd") is false.
 *
 * Return an integer denoting the number of index pairs (i, j) such that i < j, and
 * isPrefixAndSuffix(words[i], words[j]) is true.
 *
 * Example 1:
 *
 * Input: words = ["a","aba","ababa","aa"]
 * Output: 4
 * Explanation: In this example, the counted index pairs are:
 * i = 0 and j = 1 because isPrefixAndSuffix("a", "aba") is true.
 * i = 0 and j = 2 because isPrefixAndSuffix("a", "ababa") is true.
 * i = 0 and j = 3 because isPrefixAndSuffix("a", "aa") is true.
 * i = 1 and j = 2 because isPrefixAndSuffix("aba", "ababa") is true.
 * Therefore, the answer is 4.
 *
 * Example 2:
 *
 * Input: words = ["pa","papa","ma","mama"]
 * Output: 2
 * Explanation: In this example, the counted index pairs are:
 * i = 0 and j = 1 because isPrefixAndSuffix("pa", "papa") is true.
 * i = 2 and j = 3 because isPrefixAndSuffix("ma", "mama") is true.
 * Therefore, the answer is 2.
 *
 * Example 3:
 *
 * Input: words = ["abab","ab"]
 * Output: 0
 * Explanation: In this example, the only valid index pair is i = 0 and j = 1, and isPrefixAndSuffix("abab",
 * "ab") is false.
 * Therefore, the answer is 0.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 50
 *
 * - 1 <= words[i].length <= 10
 *
 * - words[i] consists only of lowercase English letters.
 */
public class Solution3042_CountPrefixAndSuffixPairsI_Approach2 {

    public int countPrefixSuffixPairs(String[] words) {
        int n = words.length;
        int count = 0;

        // Step 1: Iterate over each word
        for (int i = 0; i < n; i++) {
            Trie prefixTrie = new Trie();
            Trie suffixTrie = new Trie();

            // Step 2: Insert the current word into the prefix Trie
            prefixTrie.insert(words[i]);

            // Step 3: Reverse the word and insert it into the suffix Trie
            String revWord = new StringBuilder(words[i]).reverse().toString();
            suffixTrie.insert(revWord);

            // Step 4: Iterate over all previous words
            for (int j = 0; j < i; j++) {
                // Step 5: Skip words[j] if it is longer than words[i]
                if (words[j].length() > words[i].length()) continue;

                // Step 6: Extract the prefix and reversed prefix of words[j]
                String prefixWord = words[j];
                String revPrefixWord = new StringBuilder(prefixWord)
                    .reverse()
                    .toString();

                // Step 7: Check if words[j] is both a prefix and suffix of words[i]
                if (
                    prefixTrie.startsWith(prefixWord) &&
                    suffixTrie.startsWith(revPrefixWord)
                ) {
                    count++;
                }
            }
        }

        // Step 8: Return the total count of valid pairs
        return count;
    }
}
