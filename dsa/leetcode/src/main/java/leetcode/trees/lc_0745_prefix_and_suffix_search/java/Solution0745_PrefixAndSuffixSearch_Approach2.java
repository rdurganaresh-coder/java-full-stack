package leetcode.trees.lc_0745_prefix_and_suffix_search.java;

// Problem: Prefix and Suffix Search
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/prefix-and-suffix-search/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #745 - Prefix and Suffix Search (Hard)
 *
 * Design a special dictionary that searches the words in it by a prefix and a suffix.
 *
 * Implement the WordFilter class:
 *
 * - WordFilter(string[] words) Initializes the object with the words in the dictionary.
 *
 * - f(string pref, string suff) Returns the index of the word in the dictionary, which has the prefix pref
 * and the suffix suff. If there is more than one valid index, return the largest of them. If there is no
 * such word in the dictionary, return -1.
 *
 * Example 1:
 *
 * Input
 * ["WordFilter", "f"]
 * [[["apple"]], ["a", "e"]]
 * Output
 * [null, 0]
 * Explanation
 * WordFilter wordFilter = new WordFilter(["apple"]);
 * wordFilter.f("a", "e"); // return 0, because the word at index 0 has prefix = "a" and suffix = "e".
 *
 * Constraints:
 *
 * - 1 <= words.length <= 10^4
 *
 * - 1 <= words[i].length <= 7
 *
 * - 1 <= pref.length, suff.length <= 7
 *
 * - words[i], pref and suff consist of lowercase English letters only.
 *
 * - At most 10^4 calls will be made to the function f.
 */
public class Solution0745_PrefixAndSuffixSearch_Approach2 {
    class WordFilter {
        TrieNode trie;
        public WordFilter(String[] words) {
            trie = new TrieNode();
            int wt = 0;
            for (String word: words) {
                TrieNode cur = trie;
                cur.weight = wt;
                int L = word.length();
                char[] chars = word.toCharArray();
                for (int i = 0; i < L; ++i) {
    
                    TrieNode tmp = cur;
                    for (int j = i; j < L; ++j) {
                        int code = (chars[j] - '`') * 27;
                        if (tmp.children.get(code) == null) {
                            tmp.children.put(code, new TrieNode());
                        }
                        tmp = tmp.children.get(code);
                        tmp.weight = wt;
                    }
    
                    tmp = cur;
                    for (int k = L - 1 - i; k >= 0; --k) {
                        int code = (chars[k] - '`');
                        if (tmp.children.get(code) == null) {
                            tmp.children.put(code, new TrieNode());
                        }
                        tmp = tmp.children.get(code);
                        tmp.weight = wt;
                    }
    
                    int code = (chars[i] - '`') * 27 + (chars[L - 1 - i] - '`');
                    if (cur.children.get(code) == null) {
                        cur.children.put(code, new TrieNode());
                    }
                    cur = cur.children.get(code);
                    cur.weight = wt;
    
                }
                wt++;
            }
        }
    
        public int f(String prefix, String suffix) {
            TrieNode cur = trie;
            int i = 0, j = suffix.length() - 1;
            while (i < prefix.length() || j >= 0) {
                char c1 = i < prefix.length() ? prefix.charAt(i) : '`';
                char c2 = j >= 0 ? suffix.charAt(j) : '`';
                int code = (c1 - '`') * 27 + (c2 - '`');
                cur = cur.children.get(code);
                if (cur == null) {
                    return -1;
                }
                i++;
                j--;
            }
            return cur.weight;
        }
    }
    
    class TrieNode {
        Map<Integer, TrieNode> children;
        int weight;
        public TrieNode() {
            children = new HashMap();
            weight = 0;
        }
    }
}
