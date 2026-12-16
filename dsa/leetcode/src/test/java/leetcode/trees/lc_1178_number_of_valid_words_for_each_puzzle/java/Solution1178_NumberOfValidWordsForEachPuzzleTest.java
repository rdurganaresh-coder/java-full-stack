package leetcode.trees.lc_1178_number_of_valid_words_for_each_puzzle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1178_NumberOfValidWordsForEachPuzzle}.
 * Problem: Number of Valid Words for Each Puzzle - https://leetcode.com/problems/number-of-valid-words-for-each-puzzle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1178_NumberOfValidWordsForEachPuzzleTest {

    private final Solution1178_NumberOfValidWordsForEachPuzzle solution = new Solution1178_NumberOfValidWordsForEachPuzzle();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["aaaa","asas","able","ability","actt","actor","access"], puzzles = ["aboveyz","abrodyz","abslute","absoryz","actresz","gaswxyz"]
        // Output: [1,1,3,2,4,0]
        String[] words = new String[]{"aaaa", "asas", "able", "ability", "actt", "actor", "access"};
        String[] puzzles = new String[]{"aboveyz", "abrodyz", "abslute", "absoryz", "actresz", "gaswxyz"};
        List<Integer> expected = List.of(1, 1, 3, 2, 4, 0);

        List<Integer> actual = solution.findNumOfValidWords(words, puzzles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["apple","pleas","please"], puzzles = ["aelwxyz","aelpxyz","aelpsxy","saelpxy","xaelpsy"]
        // Output: [0,1,3,2,0]
        String[] words = new String[]{"apple", "pleas", "please"};
        String[] puzzles = new String[]{"aelwxyz", "aelpxyz", "aelpsxy", "saelpxy", "xaelpsy"};
        List<Integer> expected = List.of(0, 1, 3, 2, 0);

        List<Integer> actual = solution.findNumOfValidWords(words, puzzles);

        assertEquals(expected, actual);
    }
}
