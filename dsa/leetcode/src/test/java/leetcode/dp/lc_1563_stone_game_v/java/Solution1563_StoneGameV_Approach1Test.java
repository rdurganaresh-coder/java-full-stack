package leetcode.dp.lc_1563_stone_game_v.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1563_StoneGameV_Approach1}.
 * Problem: Stone Game V - https://leetcode.com/problems/stone-game-v/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1563_StoneGameV_Approach1Test {

    private final Solution1563_StoneGameV_Approach1 solution = new Solution1563_StoneGameV_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stoneValue = [6,2,3,4,5,5]
        // Output: 18
        int[] stoneValue = new int[]{6, 2, 3, 4, 5, 5};
        int expected = 18;

        int actual = solution.stoneGameV(stoneValue);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stoneValue = [7,7,7,7,7,7,7]
        // Output: 28
        int[] stoneValue = new int[]{7, 7, 7, 7, 7, 7, 7};
        int expected = 28;

        int actual = solution.stoneGameV(stoneValue);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  stoneValue = [4]
        // Output: 0
        int[] stoneValue = new int[]{4};
        int expected = 0;

        int actual = solution.stoneGameV(stoneValue);

        assertEquals(expected, actual);
    }
}
