package leetcode.math_bits.lc_0390_elimination_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0390_EliminationGame_Approach2}.
 * Problem: Elimination Game - https://leetcode.com/problems/elimination-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0390_EliminationGame_Approach2Test {

    private final Solution0390_EliminationGame_Approach2 solution = new Solution0390_EliminationGame_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 9
        // Output: 6
        int n = 9;
        int expected = 6;

        int actual = solution.lastRemaining(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        int expected = 1;

        int actual = solution.lastRemaining(n);

        assertEquals(expected, actual);
    }
}
