package leetcode.strings.lc_0127_word_ladder.java;

// Problem: Word Ladder
// Approach 1/2: 【Video】bidirectional BFS solution
// Source: https://leetcode.com/problems/word-ladder/

import java.util.*;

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
public class Solution0127_WordLadder_Approach1 {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) return 0;

        Set<String> beginSet = new HashSet<>();
        Set<String> endSet = new HashSet<>();
        Set<String> visited = new HashSet<>();

        beginSet.add(beginWord);
        endSet.add(endWord);
        int steps = 1;

        while (!beginSet.isEmpty() && !endSet.isEmpty()) {
            if (beginSet.size() > endSet.size()) {
                Set<String> temp = beginSet;
                beginSet = endSet;
                endSet = temp;
            }

            Set<String> nextSet = new HashSet<>();

            for (String word : beginSet) {
                for (int i = 0; i < word.length(); i++) {
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == word.charAt(i)) continue;

                        String newWord = word.substring(0, i) + c + word.substring(i + 1);
                        if (endSet.contains(newWord)) return steps + 1;

                        if (wordSet.contains(newWord) && !visited.contains(newWord)) {
                            visited.add(newWord);
                            nextSet.add(newWord);
                        }
                    }
                }
            }

            beginSet = nextSet;
            steps++;
        }

        return 0;        
    }
}
