package leetcode.math_bits.lc_1927_sum_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1927_SumGame_Approach3}.
 * Problem: Sum Game - https://leetcode.com/problems/sum-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1927_SumGame_Approach3Test {

    private final Solution1927_SumGame_Approach3 solution = new Solution1927_SumGame_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "5023"
        // Output: false
        String num = "5023";
        boolean expected = false;

        boolean actual = solution.sumGame(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "25??"
        // Output: true
        String num = "25??";
        boolean expected = true;

        boolean actual = solution.sumGame(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "?3295???"
        // Output: false
        String num = "?3295???";
        boolean expected = false;

        boolean actual = solution.sumGame(num);

        assertEquals(expected, actual);
    }
}
