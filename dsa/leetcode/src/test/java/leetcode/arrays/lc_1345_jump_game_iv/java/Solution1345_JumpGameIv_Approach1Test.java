package leetcode.arrays.lc_1345_jump_game_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1345_JumpGameIv_Approach1}.
 * Problem: Jump Game IV - https://leetcode.com/problems/jump-game-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1345_JumpGameIv_Approach1Test {

    private final Solution1345_JumpGameIv_Approach1 solution = new Solution1345_JumpGameIv_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [100,-23,-23,404,100,23,23,23,3,404]
        // Output: 3
        int[] arr = new int[]{100, -23, -23, 404, 100, 23, 23, 23, 3, 404};
        int expected = 3;

        int actual = solution.minJumps(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [7]
        // Output: 0
        int[] arr = new int[]{7};
        int expected = 0;

        int actual = solution.minJumps(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [7,6,9,6,9,6,9,7]
        // Output: 1
        int[] arr = new int[]{7, 6, 9, 6, 9, 6, 9, 7};
        int expected = 1;

        int actual = solution.minJumps(arr);

        assertEquals(expected, actual);
    }
}
