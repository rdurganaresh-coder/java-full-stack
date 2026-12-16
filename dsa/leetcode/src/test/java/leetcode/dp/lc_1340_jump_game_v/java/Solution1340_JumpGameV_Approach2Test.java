package leetcode.dp.lc_1340_jump_game_v.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1340_JumpGameV_Approach2}.
 * Problem: Jump Game V - https://leetcode.com/problems/jump-game-v/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1340_JumpGameV_Approach2Test {

    private final Solution1340_JumpGameV_Approach2 solution = new Solution1340_JumpGameV_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [6,4,14,6,8,13,9,7,10,6,12], d = 2
        // Output: 4
        int[] arr = new int[]{6, 4, 14, 6, 8, 13, 9, 7, 10, 6, 12};
        int d = 2;
        int expected = 4;

        int actual = solution.maxJumps(arr, d);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [3,3,3,3,3], d = 3
        // Output: 1
        int[] arr = new int[]{3, 3, 3, 3, 3};
        int d = 3;
        int expected = 1;

        int actual = solution.maxJumps(arr, d);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [7,6,5,4,3,2,1], d = 1
        // Output: 7
        int[] arr = new int[]{7, 6, 5, 4, 3, 2, 1};
        int d = 1;
        int expected = 7;

        int actual = solution.maxJumps(arr, d);

        assertEquals(expected, actual);
    }
}
