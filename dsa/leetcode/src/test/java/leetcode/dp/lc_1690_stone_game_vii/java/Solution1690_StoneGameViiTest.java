package leetcode.dp.lc_1690_stone_game_vii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1690_StoneGameVii}.
 * Problem: Stone Game VII - https://leetcode.com/problems/stone-game-vii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1690_StoneGameViiTest {

    private final Solution1690_StoneGameVii solution = new Solution1690_StoneGameVii();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stones = [5,3,1,4,2]
        // Output: 6
        int[] stones = new int[]{5, 3, 1, 4, 2};
        int expected = 6;

        int actual = solution.stoneGameVII(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stones = [7,90,5,1,100,10,10,2]
        // Output: 122
        int[] stones = new int[]{7, 90, 5, 1, 100, 10, 10, 2};
        int expected = 122;

        int actual = solution.stoneGameVII(stones);

        assertEquals(expected, actual);
    }
}
