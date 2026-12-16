package leetcode.math_bits.lc_2038_remove_colored_pieces_if_both_neighbors_are_the_same_color.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColor}.
 * Problem: Remove Colored Pieces if Both Neighbors are the Same Color - https://leetcode.com/problems/remove-colored-pieces-if-both-neighbors-are-the-same-color/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColorTest {

    private final Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColor solution = new Solution2038_RemoveColoredPiecesIfBothNeighborsAreTheSameColor();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  colors = "AAABABB"
        // Output: true
        String colors = "AAABABB";
        boolean expected = true;

        boolean actual = solution.winnerOfGame(colors);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  colors = "AA"
        // Output: false
        String colors = "AA";
        boolean expected = false;

        boolean actual = solution.winnerOfGame(colors);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  colors = "ABBBBBBBAAA"
        // Output: false
        String colors = "ABBBBBBBAAA";
        boolean expected = false;

        boolean actual = solution.winnerOfGame(colors);

        assertEquals(expected, actual);
    }
}
