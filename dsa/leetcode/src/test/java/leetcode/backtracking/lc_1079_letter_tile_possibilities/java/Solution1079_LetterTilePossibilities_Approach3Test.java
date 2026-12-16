package leetcode.backtracking.lc_1079_letter_tile_possibilities.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1079_LetterTilePossibilities_Approach3}.
 * Problem: Letter Tile Possibilities - https://leetcode.com/problems/letter-tile-possibilities/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1079_LetterTilePossibilities_Approach3Test {

    private final Solution1079_LetterTilePossibilities_Approach3 solution = new Solution1079_LetterTilePossibilities_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tiles = "AAB"
        // Output: 8
        String tiles = "AAB";
        int expected = 8;

        int actual = solution.numTilePossibilities(tiles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tiles = "AAABBC"
        // Output: 188
        String tiles = "AAABBC";
        int expected = 188;

        int actual = solution.numTilePossibilities(tiles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  tiles = "V"
        // Output: 1
        String tiles = "V";
        int expected = 1;

        int actual = solution.numTilePossibilities(tiles);

        assertEquals(expected, actual);
    }
}
