package leetcode.matrix.lc_2018_check_if_word_can_be_placed_in_crossword.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2018_CheckIfWordCanBePlacedInCrossword}.
 * Problem: Check if Word Can Be Placed In Crossword - https://leetcode.com/problems/check-if-word-can-be-placed-in-crossword/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2018_CheckIfWordCanBePlacedInCrosswordTest {

    private final Solution2018_CheckIfWordCanBePlacedInCrossword solution = new Solution2018_CheckIfWordCanBePlacedInCrossword();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = [["#", " ", "#"], [" ", " ", "#"], ["#", "c", " "]], word = "abc"
        // Output: true
        char[][] board = new char[][]{{'#', ' ', '#'}, {' ', ' ', '#'}, {'#', 'c', ' '}};
        String word = "abc";
        boolean expected = true;

        boolean actual = solution.placeWordInCrossword(board, word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = [[" ", "#", "a"], [" ", "#", "c"], [" ", "#", "a"]], word = "ac"
        // Output: false
        char[][] board = new char[][]{{' ', '#', 'a'}, {' ', '#', 'c'}, {' ', '#', 'a'}};
        String word = "ac";
        boolean expected = false;

        boolean actual = solution.placeWordInCrossword(board, word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  board = [["#", " ", "#"], [" ", " ", "#"], ["#", " ", "c"]], word = "ca"
        // Output: true
        char[][] board = new char[][]{{'#', ' ', '#'}, {' ', ' ', '#'}, {'#', ' ', 'c'}};
        String word = "ca";
        boolean expected = true;

        boolean actual = solution.placeWordInCrossword(board, word);

        assertEquals(expected, actual);
    }
}
