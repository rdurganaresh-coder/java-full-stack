package leetcode.arrays.lc_0822_card_flipping_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0822_CardFlippingGame_Approach1}.
 * Problem: Card Flipping Game - https://leetcode.com/problems/card-flipping-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0822_CardFlippingGame_Approach1Test {

    private final Solution0822_CardFlippingGame_Approach1 solution = new Solution0822_CardFlippingGame_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  fronts = [1,2,4,4,7], backs = [1,3,4,1,3]
        // Output: 2
        int[] fronts = new int[]{1, 2, 4, 4, 7};
        int[] backs = new int[]{1, 3, 4, 1, 3};
        int expected = 2;

        int actual = solution.flipgame(fronts, backs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  fronts = [1], backs = [1]
        // Output: 0
        int[] fronts = new int[]{1};
        int[] backs = new int[]{1};
        int expected = 0;

        int actual = solution.flipgame(fronts, backs);

        assertEquals(expected, actual);
    }
}
