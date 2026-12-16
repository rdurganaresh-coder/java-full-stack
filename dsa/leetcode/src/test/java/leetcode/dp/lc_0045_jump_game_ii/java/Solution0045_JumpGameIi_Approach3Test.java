package leetcode.dp.lc_0045_jump_game_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0045_JumpGameIi_Approach3}.
 * Problem: Jump Game II - https://leetcode.com/problems/jump-game-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0045_JumpGameIi_Approach3Test {

    private final Solution0045_JumpGameIi_Approach3 solution = new Solution0045_JumpGameIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,1,1,4]
        // Output: 2
        int[] nums = new int[]{2, 3, 1, 1, 4};
        int expected = 2;

        int actual = solution.jump(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,0,1,4]
        // Output: 2
        int[] nums = new int[]{2, 3, 0, 1, 4};
        int expected = 2;

        int actual = solution.jump(nums);

        assertEquals(expected, actual);
    }
}
