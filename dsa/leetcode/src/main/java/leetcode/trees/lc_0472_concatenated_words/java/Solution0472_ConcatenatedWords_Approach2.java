package leetcode.trees.lc_0472_concatenated_words.java;

// Problem: Concatenated Words
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/concatenated-words/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #472 - Concatenated Words (Hard)
 *
 * Given an array of strings words (without duplicates), return all the concatenated words in the given list
 * of words.
 *
 * A concatenated word is defined as a string that is comprised entirely of at least two shorter words (not
 * necessarily distinct) in the given array.
 *
 * Example 1:
 *
 * Input: words = ["cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"]
 * Output: ["catsdogcats","dogcatsdog","ratcatdogcat"]
 * Explanation: "catsdogcats" can be concatenated by "cats", "dog" and "cats";
 * "dogcatsdog" can be concatenated by "dog", "cats" and "dog";
 * "ratcatdogcat" can be concatenated by "rat", "cat", "dog" and "cat".
 *
 * Example 2:
 *
 * Input: words = ["cat","dog","catdog"]
 * Output: ["catdog"]
 *
 * Constraints:
 *
 * - 1 <= words.length <= 10^4
 *
 * - 1 <= words[i].length <= 30
 *
 * - words[i] consists of only lowercase English letters.
 *
 * - All the strings of words are unique.
 *
 * - 1 <= sum(words[i].length) <= 10^5
 */
public class Solution0472_ConcatenatedWords_Approach2 {
    private boolean dfs(final String word, int length, final boolean[] visited, final Set<String> dictionary) {
        if (length == word.length()) {
            return true;
        }
        if (visited[length]) {
            return false;
        }
        visited[length] = true;
        for (int i = word.length() - (length == 0 ? 1 : 0); i > length; --i) {
            if (dictionary.contains(word.substring(length, i)) 
                && dfs(word, i, visited, dictionary)) {
                return true;
            }
            
        }
        return false;
    }
    
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        final Set<String> dictionary = new HashSet<>(Arrays.asList(words));
        final List<String> answer = new ArrayList<>();
        for (final String word : words) {
            final int length = word.length();
            final boolean[] visited = new boolean[length];
            if (dfs(word, 0, visited, dictionary)) {
                answer.add(word);
            }
        }
        return answer;   
    }
}
