package leetcode.arrays.lc_2293_min_max_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2293_MinMaxGame}.
 * Problem: Min Max Game - https://leetcode.com/problems/min-max-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2293_MinMaxGameTest {

    private final Solution2293_MinMaxGame solution = new Solution2293_MinMaxGame();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,5,2,4,8,2,2]
        // Output: 1
        int[] nums = new int[]{1, 3, 5, 2, 4, 8, 2, 2};
        int expected = 1;

        int actual = solution.minMaxGame(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3]
        // Output: 3
        int[] nums = new int[]{3};
        int expected = 3;

        int actual = solution.minMaxGame(nums);

        assertEquals(expected, actual);
    }
}
