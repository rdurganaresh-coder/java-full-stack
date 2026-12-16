package leetcode.strings.lc_0127_word_ladder.java;

// Problem: Word Ladder
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/word-ladder/

import java.util.*;

package java;

/**
 * [PROBLEM STATEMENT]
 * #127 - Word Ladder (Hard)
 *
 * A transformation sequence from word beginWord to word endWord using a dictionary wordList is a sequence
 * of words beginWord -> s_1 -> s_2 -> ... -> s_k such that:
 *
 * - Every adjacent pair of words differs by a single letter.
 *
 * - Every s_i for 1 <= i <= k is in wordList. Note that beginWord does not need to be in wordList.
 *
 * - s_k == endWord
 *
 * Given two words, beginWord and endWord, and a dictionary wordList, return the number of words in the
 * shortest transformation sequence from beginWord to endWord, or 0 if no such sequence exists.
 *
 * Example 1:
 *
 * Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
 * Output: 5
 * Explanation: One shortest transformation sequence is "hit" -> "hot" -> "dot" -> "dog" -> cog", which is 5
 * words long.
 *
 * Example 2:
 *
 * Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
 * Output: 0
 * Explanation: The endWord "cog" is not in wordList, therefore there is no valid transformation sequence.
 *
 * Constraints:
 *
 * - 1 <= beginWord.length <= 10
 *
 * - endWord.length == beginWord.length
 *
 * - 1 <= wordList.length <= 5000
 *
 * - wordList[i].length == beginWord.length
 *
 * - beginWord, endWord, and wordList[i] consist of lowercase English letters.
 *
 * - beginWord != endWord
 *
 * - All the words in wordList are unique.
 */
public class Solution0127_WordLadder_Approach2 {

    public int ladderLength(
        String beginWord,
        String endWord,
        List<String> wordList
    ) {
        Map<String, List<String>> adjlist = new HashMap<>();
        wordList.add(beginWord);
        for (String word : wordList) {
            StringBuilder string = null;
            for (int i = 0; i < word.length(); i++) {
                string = new StringBuilder(word);
                string.setCharAt(i, '*');
                List<String> wordlist = adjlist.getOrDefault(
                    string.toString(),
                    new ArrayList<String>()
                );
                wordlist.add(word);
                adjlist.put(string.toString(), wordlist);
            }
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        Set<String> visited = new HashSet<>();
        visited.add(beginWord);
        int step = 1;
        StringBuilder string = null;
        while (!queue.isEmpty()) {
            step++;
            int size = queue.size();
            for (int j = 0; j < size; j++) {
                String str = queue.poll();

                for (int i = 0; i < str.length(); i++) {
                    string = new StringBuilder(str);
                    string.setCharAt(i, '*');
                    for (String pat : adjlist.get(string.toString())) {
                        if (pat.equals(endWord)) {
                            return step;
                        }
                        if (visited.contains(pat)) {
                            continue;
                        }
                        queue.offer(pat);
                        visited.add(pat);
                    }
                }
            }
            // step++;
        }
        return 0;
    }
}
