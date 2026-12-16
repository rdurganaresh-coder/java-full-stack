package leetcode.dp.lc_1255_maximum_score_words_formed_by_letters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1255_MaximumScoreWordsFormedByLetters_Approach2}.
 * Problem: Maximum Score Words Formed by Letters - https://leetcode.com/problems/maximum-score-words-formed-by-letters/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1255_MaximumScoreWordsFormedByLetters_Approach2Test {

    private final Solution1255_MaximumScoreWordsFormedByLetters_Approach2 solution = new Solution1255_MaximumScoreWordsFormedByLetters_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["dog","cat","dad","good"], letters = ["a","a","c","d","d","d","g","o","o"], score = [1,0,9,5,0,0,3,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0,0,0,0,0]
        // Output: 23
        String[] words = new String[]{"dog", "cat", "dad", "good"};
        char[] letters = new char[]{'a', 'a', 'c', 'd', 'd', 'd', 'g', 'o', 'o'};
        int[] score = new int[]{1, 0, 9, 5, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int expected = 23;

        int actual = solution.maxScoreWords(words, letters, score);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["xxxz","ax","bx","cx"], letters = ["z","a","b","c","x","x","x"], score = [4,4,4,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,5,0,10]
        // Output: 27
        String[] words = new String[]{"xxxz", "ax", "bx", "cx"};
        char[] letters = new char[]{'z', 'a', 'b', 'c', 'x', 'x', 'x'};
        int[] score = new int[]{4, 4, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 0, 10};
        int expected = 27;

        int actual = solution.maxScoreWords(words, letters, score);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["leetcode"], letters = ["l","e","t","c","o","d"], score = [0,0,1,1,1,0,0,0,0,0,0,1,0,0,1,0,0,0,0,1,0,0,0,0,0,0]
        // Output: 0
        String[] words = new String[]{"leetcode"};
        char[] letters = new char[]{'l', 'e', 't', 'c', 'o', 'd'};
        int[] score = new int[]{0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0};
        int expected = 0;

        int actual = solution.maxScoreWords(words, letters, score);

        assertEquals(expected, actual);
    }
}
