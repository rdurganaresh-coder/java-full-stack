package leetcode.heaps.lc_2974_minimum_number_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2974_MinimumNumberGame}.
 * Problem: Minimum Number Game - https://leetcode.com/problems/minimum-number-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2974_MinimumNumberGameTest {

    private final Solution2974_MinimumNumberGame solution = new Solution2974_MinimumNumberGame();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,4,2,3]
        // Output: [3,2,5,4]
        int[] nums = new int[]{5, 4, 2, 3};
        int[] expected = new int[]{3, 2, 5, 4};

        int[] actual = solution.numberGame(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,5]
        // Output: [5,2]
        int[] nums = new int[]{2, 5};
        int[] expected = new int[]{5, 2};

        int[] actual = solution.numberGame(nums);

        assertArrayEquals(expected, actual);
    }
}
