package leetcode.dp.lc_0877_stone_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0877_StoneGame_Approach2}.
 * Problem: Stone Game - https://leetcode.com/problems/stone-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0877_StoneGame_Approach2Test {

    private final Solution0877_StoneGame_Approach2 solution = new Solution0877_StoneGame_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  piles = [5,3,4,5]
        // Output: true
        int[] piles = new int[]{5, 3, 4, 5};
        boolean expected = true;

        boolean actual = solution.stoneGame(piles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  piles = [3,7,2,3]
        // Output: true
        int[] piles = new int[]{3, 7, 2, 3};
        boolean expected = true;

        boolean actual = solution.stoneGame(piles);

        assertEquals(expected, actual);
    }
}
