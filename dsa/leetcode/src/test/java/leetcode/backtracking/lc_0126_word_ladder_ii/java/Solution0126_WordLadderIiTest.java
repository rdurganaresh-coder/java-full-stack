package leetcode.backtracking.lc_0126_word_ladder_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0126_WordLadderIi}.
 * Problem: Word Ladder II - https://leetcode.com/problems/word-ladder-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0126_WordLadderIiTest {

    private final Solution0126_WordLadderIi solution = new Solution0126_WordLadderIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
        // Output: [["hit","hot","dot","dog","cog"],["hit","hot","lot","log","cog"]]
        String beginWord = "hit";
        String endWord = "cog";
        List<String> wordList = new ArrayList<>(List.of("hot", "dot", "dog", "lot", "log", "cog"));
        List<List<String>> expected = List.of(List.of("hit", "hot", "dot", "dog", "cog"), List.of("hit", "hot", "lot", "log", "cog"));

        List<List<String>> actual = solution.findLadders(beginWord, endWord, wordList);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
        // Output: []
        String beginWord = "hit";
        String endWord = "cog";
        List<String> wordList = new ArrayList<>(List.of("hot", "dot", "dog", "lot", "log"));
        List<List<String>> expected = List.of();

        List<List<String>> actual = solution.findLadders(beginWord, endWord, wordList);

        assertEquals(expected, actual);
    }
}
