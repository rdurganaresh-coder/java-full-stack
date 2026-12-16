package leetcode.math_bits.lc_3360_stone_removal_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3360_StoneRemovalGame_Approach1}.
 * Problem: Stone Removal Game - https://leetcode.com/problems/stone-removal-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3360_StoneRemovalGame_Approach1Test {

    private final Solution3360_StoneRemovalGame_Approach1 solution = new Solution3360_StoneRemovalGame_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 12
        // Output: true
        int n = 12;
        boolean expected = true;

        boolean actual = solution.canAliceWin(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: false
        int n = 1;
        boolean expected = false;

        boolean actual = solution.canAliceWin(n);

        assertEquals(expected, actual);
    }
}
