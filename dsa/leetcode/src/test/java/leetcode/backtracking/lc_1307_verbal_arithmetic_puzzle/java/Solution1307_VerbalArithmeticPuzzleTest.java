package leetcode.backtracking.lc_1307_verbal_arithmetic_puzzle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1307_VerbalArithmeticPuzzle}.
 * Problem: Verbal Arithmetic Puzzle - https://leetcode.com/problems/verbal-arithmetic-puzzle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1307_VerbalArithmeticPuzzleTest {

    private final Solution1307_VerbalArithmeticPuzzle solution = new Solution1307_VerbalArithmeticPuzzle();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["SEND","MORE"], result = "MONEY"
        // Output: true
        String[] words = new String[]{"SEND", "MORE"};
        String result = "MONEY";
        boolean expected = true;

        boolean actual = solution.isSolvable(words, result);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["SIX","SEVEN","SEVEN"], result = "TWENTY"
        // Output: true
        String[] words = new String[]{"SIX", "SEVEN", "SEVEN"};
        String result = "TWENTY";
        boolean expected = true;

        boolean actual = solution.isSolvable(words, result);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["LEET","CODE"], result = "POINT"
        // Output: false
        String[] words = new String[]{"LEET", "CODE"};
        String result = "POINT";
        boolean expected = false;

        boolean actual = solution.isSolvable(words, result);

        assertEquals(expected, actual);
    }
}
