package leetcode.trees.lc_0212_word_search_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0212_WordSearchIi}.
 * Problem: Word Search II - https://leetcode.com/problems/word-search-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0212_WordSearchIiTest {

    private final Solution0212_WordSearchIi solution = new Solution0212_WordSearchIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]], words = ["oath","pea","eat","rain"]
        // Output: ["eat","oath"]
        char[][] board = new char[][]{{'o', 'a', 'a', 'n'}, {'e', 't', 'a', 'e'}, {'i', 'h', 'k', 'r'}, {'i', 'f', 'l', 'v'}};
        String[] words = new String[]{"oath", "pea", "eat", "rain"};
        List<String> expected = List.of("eat", "oath");

        List<String> actual = solution.findWords(board, words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = [["a","b"],["c","d"]], words = ["abcb"]
        // Output: []
        char[][] board = new char[][]{{'a', 'b'}, {'c', 'd'}};
        String[] words = new String[]{"abcb"};
        List<String> expected = List.of();

        List<String> actual = solution.findWords(board, words);

        assertEquals(expected, actual);
    }
}
