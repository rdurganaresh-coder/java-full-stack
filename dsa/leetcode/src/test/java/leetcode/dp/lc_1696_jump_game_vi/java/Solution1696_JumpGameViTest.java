package leetcode.dp.lc_1696_jump_game_vi.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1696_JumpGameVi}.
 * Problem: Jump Game VI - https://leetcode.com/problems/jump-game-vi/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1696_JumpGameViTest {

    private final Solution1696_JumpGameVi solution = new Solution1696_JumpGameVi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,-1,-2,4,-7,3], k = 2
        // Output: 7
        int[] nums = new int[]{1, -1, -2, 4, -7, 3};
        int k = 2;
        int expected = 7;

        int actual = solution.maxResult(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,-5,-2,4,0,3], k = 3
        // Output: 17
        int[] nums = new int[]{10, -5, -2, 4, 0, 3};
        int k = 3;
        int expected = 17;

        int actual = solution.maxResult(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,-5,-20,4,-1,3,-6,-3], k = 2
        // Output: 0
        int[] nums = new int[]{1, -5, -20, 4, -1, 3, -6, -3};
        int k = 2;
        int expected = 0;

        int actual = solution.maxResult(nums, k);

        assertEquals(expected, actual);
    }
}
