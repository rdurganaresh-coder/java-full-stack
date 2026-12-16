package leetcode.dp.lc_1872_stone_game_viii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1872_StoneGameViii_Approach1}.
 * Problem: Stone Game VIII - https://leetcode.com/problems/stone-game-viii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1872_StoneGameViii_Approach1Test {

    private final Solution1872_StoneGameViii_Approach1 solution = new Solution1872_StoneGameViii_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stones = [-1,2,-3,4,-5]
        // Output: 5
        int[] stones = new int[]{-1, 2, -3, 4, -5};
        int expected = 5;

        int actual = solution.stoneGameVIII(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stones = [7,-6,5,10,5,-2,-6]
        // Output: 13
        int[] stones = new int[]{7, -6, 5, 10, 5, -2, -6};
        int expected = 13;

        int actual = solution.stoneGameVIII(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  stones = [-10,-12]
        // Output: -22
        int[] stones = new int[]{-10, -12};
        int expected = -22;

        int actual = solution.stoneGameVIII(stones);

        assertEquals(expected, actual);
    }
}
