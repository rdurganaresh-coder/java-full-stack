package leetcode.arrays.lc_2682_find_the_losers_of_the_circular_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2682_FindTheLosersOfTheCircularGame}.
 * Problem: Find the Losers of the Circular Game - https://leetcode.com/problems/find-the-losers-of-the-circular-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2682_FindTheLosersOfTheCircularGameTest {

    private final Solution2682_FindTheLosersOfTheCircularGame solution = new Solution2682_FindTheLosersOfTheCircularGame();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, k = 2
        // Output: [4,5]
        int n = 5;
        int k = 2;
        int[] expected = new int[]{4, 5};

        int[] actual = solution.circularGameLosers(n, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, k = 4
        // Output: [2,3,4]
        int n = 4;
        int k = 4;
        int[] expected = new int[]{2, 3, 4};

        int[] actual = solution.circularGameLosers(n, k);

        assertArrayEquals(expected, actual);
    }
}
