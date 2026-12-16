package leetcode.dp.lc_1871_jump_game_vii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1871_JumpGameVii_Approach3}.
 * Problem: Jump Game VII - https://leetcode.com/problems/jump-game-vii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1871_JumpGameVii_Approach3Test {

    private final Solution1871_JumpGameVii_Approach3 solution = new Solution1871_JumpGameVii_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "011010", minJump = 2, maxJump = 3
        // Output: true
        String s = "011010";
        int minJump = 2;
        int maxJump = 3;
        boolean expected = true;

        boolean actual = solution.canReach(s, minJump, maxJump);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "01101110", minJump = 2, maxJump = 3
        // Output: false
        String s = "01101110";
        int minJump = 2;
        int maxJump = 3;
        boolean expected = false;

        boolean actual = solution.canReach(s, minJump, maxJump);

        assertEquals(expected, actual);
    }
}
