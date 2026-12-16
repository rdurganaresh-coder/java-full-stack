package leetcode.trees.lc_2452_words_within_two_edits_of_dictionary.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2452_WordsWithinTwoEditsOfDictionary_Approach3}.
 * Problem: Words Within Two Edits of Dictionary - https://leetcode.com/problems/words-within-two-edits-of-dictionary/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2452_WordsWithinTwoEditsOfDictionary_Approach3Test {

    private final Solution2452_WordsWithinTwoEditsOfDictionary_Approach3 solution = new Solution2452_WordsWithinTwoEditsOfDictionary_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queries = ["word","note","ants","wood"], dictionary = ["wood","joke","moat"]
        // Output: ["word","note","wood"]
        String[] queries = new String[]{"word", "note", "ants", "wood"};
        String[] dictionary = new String[]{"wood", "joke", "moat"};
        List<String> expected = List.of("word", "note", "wood");

        List<String> actual = solution.twoEditWords(queries, dictionary);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queries = ["yes"], dictionary = ["not"]
        // Output: []
        String[] queries = new String[]{"yes"};
        String[] dictionary = new String[]{"not"};
        List<String> expected = List.of();

        List<String> actual = solution.twoEditWords(queries, dictionary);

        assertEquals(expected, actual);
    }
}
