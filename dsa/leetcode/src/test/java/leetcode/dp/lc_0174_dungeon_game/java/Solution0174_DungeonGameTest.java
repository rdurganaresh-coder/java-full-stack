package leetcode.dp.lc_0174_dungeon_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0174_DungeonGame}.
 * Problem: Dungeon Game - https://leetcode.com/problems/dungeon-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0174_DungeonGameTest {

    private final Solution0174_DungeonGame solution = new Solution0174_DungeonGame();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  dungeon = [[-2,-3,3],[-5,-10,1],[10,30,-5]]
        // Output: 7
        int[][] dungeon = new int[][]{{-2, -3, 3}, {-5, -10, 1}, {10, 30, -5}};
        int expected = 7;

        int actual = solution.calculateMinimumHP(dungeon);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  dungeon = [[0]]
        // Output: 1
        int[][] dungeon = new int[][]{{0}};
        int expected = 1;

        int actual = solution.calculateMinimumHP(dungeon);

        assertEquals(expected, actual);
    }
}
