package leetcode.heaps.lc_1686_stone_game_vi.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1686_StoneGameVi}.
 * Problem: Stone Game VI - https://leetcode.com/problems/stone-game-vi/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1686_StoneGameViTest {

    private final Solution1686_StoneGameVi solution = new Solution1686_StoneGameVi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  aliceValues = [1,3], bobValues = [2,1]
        // Output: 1
        int[] aliceValues = new int[]{1, 3};
        int[] bobValues = new int[]{2, 1};
        int expected = 1;

        int actual = solution.stoneGameVI(aliceValues, bobValues);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  aliceValues = [1,2], bobValues = [3,1]
        // Output: 0
        int[] aliceValues = new int[]{1, 2};
        int[] bobValues = new int[]{3, 1};
        int expected = 0;

        int actual = solution.stoneGameVI(aliceValues, bobValues);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  aliceValues = [2,4,3], bobValues = [1,6,7]
        // Output: -1
        int[] aliceValues = new int[]{2, 4, 3};
        int[] bobValues = new int[]{1, 6, 7};
        int expected = -1;

        int actual = solution.stoneGameVI(aliceValues, bobValues);

        assertEquals(expected, actual);
    }
}
