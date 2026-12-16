package leetcode.strings.lc_0127_word_ladder.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0127_WordLadder_Approach2}.
 * Problem: Word Ladder - https://leetcode.com/problems/word-ladder/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0127_WordLadder_Approach2Test {

    private final Solution0127_WordLadder_Approach2 solution = new Solution0127_WordLadder_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
        // Output: 5
        String beginWord = "hit";
        String endWord = "cog";
        List<String> wordList = new ArrayList<>(List.of("hot", "dot", "dog", "lot", "log", "cog"));
        int expected = 5;

        int actual = solution.ladderLength(beginWord, endWord, wordList);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
        // Output: 0
        String beginWord = "hit";
        String endWord = "cog";
        List<String> wordList = new ArrayList<>(List.of("hot", "dot", "dog", "lot", "log"));
        int expected = 0;

        int actual = solution.ladderLength(beginWord, endWord, wordList);

        assertEquals(expected, actual);
    }
}
