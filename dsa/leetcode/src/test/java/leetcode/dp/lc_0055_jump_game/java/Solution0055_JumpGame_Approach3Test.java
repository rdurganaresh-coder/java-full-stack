package leetcode.dp.lc_0055_jump_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0055_JumpGame_Approach3}.
 * Problem: Jump Game - https://leetcode.com/problems/jump-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0055_JumpGame_Approach3Test {

    private final Solution0055_JumpGame_Approach3 solution = new Solution0055_JumpGame_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,1,1,4]
        // Output: true
        int[] nums = new int[]{2, 3, 1, 1, 4};
        boolean expected = true;

        boolean actual = solution.canJump(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,2,1,0,4]
        // Output: false
        int[] nums = new int[]{3, 2, 1, 0, 4};
        boolean expected = false;

        boolean actual = solution.canJump(nums);

        assertEquals(expected, actual);
    }
}
