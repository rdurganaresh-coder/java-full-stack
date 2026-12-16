package leetcode.math_bits.lc_0810_chalkboard_xor_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0810_ChalkboardXorGame_Approach2}.
 * Problem: Chalkboard XOR Game - https://leetcode.com/problems/chalkboard-xor-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0810_ChalkboardXorGame_Approach2Test {

    private final Solution0810_ChalkboardXorGame_Approach2 solution = new Solution0810_ChalkboardXorGame_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,2]
        // Output: false
        int[] nums = new int[]{1, 1, 2};
        boolean expected = false;

        boolean actual = solution.xorGame(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1]
        // Output: true
        int[] nums = new int[]{0, 1};
        boolean expected = true;

        boolean actual = solution.xorGame(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3]
        // Output: true
        int[] nums = new int[]{1, 2, 3};
        boolean expected = true;

        boolean actual = solution.xorGame(nums);

        assertEquals(expected, actual);
    }
}
