package leetcode.arrays.lc_1306_jump_game_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1306_JumpGameIii_Approach1}.
 * Problem: Jump Game III - https://leetcode.com/problems/jump-game-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1306_JumpGameIii_Approach1Test {

    private final Solution1306_JumpGameIii_Approach1 solution = new Solution1306_JumpGameIii_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [4,2,3,0,3,1,2], start = 5
        // Output: true
        int[] arr = new int[]{4, 2, 3, 0, 3, 1, 2};
        int start = 5;
        boolean expected = true;

        boolean actual = solution.canReach(arr, start);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [4,2,3,0,3,1,2], start = 0
        // Output: true
        int[] arr = new int[]{4, 2, 3, 0, 3, 1, 2};
        int start = 0;
        boolean expected = true;

        boolean actual = solution.canReach(arr, start);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [3,0,2,1,2], start = 2
        // Output: false
        int[] arr = new int[]{3, 0, 2, 1, 2};
        int start = 2;
        boolean expected = false;

        boolean actual = solution.canReach(arr, start);

        assertEquals(expected, actual);
    }
}
