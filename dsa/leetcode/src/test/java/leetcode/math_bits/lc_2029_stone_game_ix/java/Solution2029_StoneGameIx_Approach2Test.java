package leetcode.math_bits.lc_2029_stone_game_ix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2029_StoneGameIx_Approach2}.
 * Problem: Stone Game IX - https://leetcode.com/problems/stone-game-ix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2029_StoneGameIx_Approach2Test {

    private final Solution2029_StoneGameIx_Approach2 solution = new Solution2029_StoneGameIx_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stones = [2,1]
        // Output: true
        int[] stones = new int[]{2, 1};
        boolean expected = true;

        boolean actual = solution.stoneGameIX(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stones = [2]
        // Output: false
        int[] stones = new int[]{2};
        boolean expected = false;

        boolean actual = solution.stoneGameIX(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  stones = [5,1,2,4,3]
        // Output: false
        int[] stones = new int[]{5, 1, 2, 4, 3};
        boolean expected = false;

        boolean actual = solution.stoneGameIX(stones);

        assertEquals(expected, actual);
    }
}
