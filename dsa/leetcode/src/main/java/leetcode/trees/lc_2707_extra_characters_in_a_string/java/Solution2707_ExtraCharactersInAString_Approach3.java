package leetcode.trees.lc_2707_extra_characters_in_a_string.java;

// Problem: Extra Characters in a String
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/extra-characters-in-a-string/

import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap();
    boolean is_word = false;
}

/**
 * [PROBLEM STATEMENT]
 * #2707 - Extra Characters in a String (Medium)
 *
 * You are given a 0-indexed string s and a dictionary of words dictionary. You have to break s into one or
 * more non-overlapping substrings such that each substring is present in dictionary. There may be some
 * extra characters in s which are not present in any of the substrings.
 *
 * Return the minimum number of extra characters left over if you break up s optimally.
 *
 * Example 1:
 *
 * Input: s = "leetscode", dictionary = ["leet","code","leetcode"]
 * Output: 1
 * Explanation: We can break s in two substrings: "leet" from index 0 to 3 and "code" from index 5 to 8.
 * There is only 1 unused character (at index 4), so we return 1.
 *
 * Example 2:
 *
 * Input: s = "sayhelloworld", dictionary = ["hello","world"]
 * Output: 3
 * Explanation: We can break s in two substrings: "hello" from index 3 to 7 and "world" from index 8 to 12.
 * The characters at indices 0, 1, 2 are not used in any substring and thus are considered as extra
 * characters. Hence, we return 3.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 50
 *
 * - 1 <= dictionary.length <= 50
 *
 * - 1 <= dictionary[i].length <= 50
 *
 * - dictionary[i] and s consists of only lowercase English letters
 *
 * - dictionary contains distinct words
 */
public class Solution2707_ExtraCharactersInAString_Approach3 {
    TrieNode root;
    Integer[] memo;
    public int minExtraChar(String s, String[] dictionary) {
        int n = s.length();
        root = buildTrie(dictionary);
        memo = new Integer[n + 1];
        return dp(0, n, s);
    }
    
    private int dp(int start, int n, String s) {
        if (start == n) {
            return 0;
        }
        if (memo[start] != null) {
            return memo[start];
        }

        TrieNode node = root;
        // To count this character as a left over character 
        // move to index 'start + 1'
        int ans = dp(start + 1, n, s) + 1;
        for (int end = start; end < n; end++) {
            char c = s.charAt(end);
            if (!node.children.containsKey(c)) {
                break;
            }
            node = node.children.get(c);
            if (node.is_word) {
                ans = Math.min(ans, dp(end + 1, n, s));
            }
        }
        
        return memo[start] = ans;
    }
    
    private TrieNode buildTrie(String[] dictionary) {
        TrieNode root = new TrieNode();
        for (String word : dictionary) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                node.children.putIfAbsent(c, new TrieNode());
                node = node.children.get(c);
            }
            node.is_word = true;
        }
        return root;
    }
}
