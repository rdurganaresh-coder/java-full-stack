package leetcode.backtracking.lc_0679_24_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0679_Problem24Game_Approach2}.
 * Problem: 24 Game - https://leetcode.com/problems/24-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0679_Problem24Game_Approach2Test {

    private final Solution0679_Problem24Game_Approach2 solution = new Solution0679_Problem24Game_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cards = [4,1,8,7]
        // Output: true
        int[] cards = new int[]{4, 1, 8, 7};
        boolean expected = true;

        boolean actual = solution.judgePoint24(cards);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cards = [1,2,1,2]
        // Output: false
        int[] cards = new int[]{1, 2, 1, 2};
        boolean expected = false;

        boolean actual = solution.judgePoint24(cards);

        assertEquals(expected, actual);
    }
}
