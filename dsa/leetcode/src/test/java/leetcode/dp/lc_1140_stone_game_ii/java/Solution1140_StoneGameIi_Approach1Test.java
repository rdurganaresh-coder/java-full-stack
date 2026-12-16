package leetcode.dp.lc_1140_stone_game_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1140_StoneGameIi_Approach1}.
 * Problem: Stone Game II - https://leetcode.com/problems/stone-game-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1140_StoneGameIi_Approach1Test {

    private final Solution1140_StoneGameIi_Approach1 solution = new Solution1140_StoneGameIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  piles = [2,7,9,4,4]
        // Output: 10
        int[] piles = new int[]{2, 7, 9, 4, 4};
        int expected = 10;

        int actual = solution.stoneGameII(piles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  piles = [1,2,3,4,5,100]
        // Output: 104
        int[] piles = new int[]{1, 2, 3, 4, 5, 100};
        int expected = 104;

        int actual = solution.stoneGameII(piles);

        assertEquals(expected, actual);
    }
}
