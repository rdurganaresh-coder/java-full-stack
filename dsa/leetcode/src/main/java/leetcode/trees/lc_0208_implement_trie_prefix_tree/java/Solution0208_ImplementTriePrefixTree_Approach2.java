package leetcode.trees.lc_0208_implement_trie_prefix_tree.java;

// Problem: Implement Trie (Prefix Tree)
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/implement-trie-prefix-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #208 - Implement Trie (Prefix Tree) (Medium)
 *
 * A trie (pronounced as "try") or prefix tree is a tree data structure used to efficiently store and
 * retrieve keys in a dataset of strings. There are various applications of this data structure, such as
 * autocomplete and spellchecker.
 *
 * Implement the Trie class:
 *
 * - Trie() Initializes the trie object.
 *
 * - void insert(String word) Inserts the string word into the trie.
 *
 * - boolean search(String word) Returns true if the string word is in the trie (i.e., was inserted before),
 * and false otherwise.
 *
 * - boolean startsWith(String prefix) Returns true if there is a previously inserted string word that has
 * the prefix prefix, and false otherwise.
 *
 * Example 1:
 *
 * Input
 * ["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
 * [[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
 * Output
 * [null, null, true, false, true, null, true]
 *
 * Explanation
 * Trie trie = new Trie();
 * trie.insert("apple");
 * trie.search("apple");   // return True
 * trie.search("app");     // return False
 * trie.startsWith("app"); // return True
 * trie.insert("app");
 * trie.search("app");     // return True
 *
 * Constraints:
 *
 * - 1 <= word.length, prefix.length <= 2000
 *
 * - word and prefix consist only of lowercase English letters.
 *
 * - At most 3 * 10^4 calls in total will be made to insert, search, and startsWith.
 */
public class Solution0208_ImplementTriePrefixTree_Approach2 {
    class Trie {
    
        Node root;
    
        public Trie() {
            root = new Node('\0'); //dummy node
        }
    
        public void insert(String word) {
            Node curr = root;
            for (char x : word.toCharArray()) {
                if (curr.children[x - 'a'] == null) {
                    curr.children[x - 'a'] = new Node(x);
                }
                curr = curr.children[x - 'a'];
            }
            curr.isWord = true;
        }
    
        public boolean search(String word) {
            Node res = getLast(word);
            return (res != null && res.isWord);
        }
    
        //helper method
        public Node getLast(String word) {
            Node curr = root;
            for (char x : word.toCharArray()) {
                if (curr.children[x - 'a'] == null) {
                    return null;
                }
    
                curr = curr.children[x - 'a'];
            }
            return curr;
        }
    
        public boolean startsWith(String prefix) {
            Node res = getLast(prefix);
            if (res == null) return false;
            return true;
        }
    
        class Node {
    
            private char value;
            private boolean isWord;
            private Node[] children;
    
            public Node(char val) {
                this.value = val;
                this.isWord = false;
                this.children = new Node[26];
            }
        }
    }
}
