package leetcode.stacks_queues.lc_1996_the_number_of_weak_characters_in_the_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1996_TheNumberOfWeakCharactersInTheGame}.
 * Problem: The Number of Weak Characters in the Game - https://leetcode.com/problems/the-number-of-weak-characters-in-the-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1996_TheNumberOfWeakCharactersInTheGameTest {

    private final Solution1996_TheNumberOfWeakCharactersInTheGame solution = new Solution1996_TheNumberOfWeakCharactersInTheGame();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  properties = [[5,5],[6,3],[3,6]]
        // Output: 0
        int[][] properties = new int[][]{{5, 5}, {6, 3}, {3, 6}};
        int expected = 0;

        int actual = solution.numberOfWeakCharacters(properties);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  properties = [[2,2],[3,3]]
        // Output: 1
        int[][] properties = new int[][]{{2, 2}, {3, 3}};
        int expected = 1;

        int actual = solution.numberOfWeakCharacters(properties);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  properties = [[1,5],[10,4],[4,3]]
        // Output: 1
        int[][] properties = new int[][]{{1, 5}, {10, 4}, {4, 3}};
        int expected = 1;

        int actual = solution.numberOfWeakCharacters(properties);

        assertEquals(expected, actual);
    }
}
