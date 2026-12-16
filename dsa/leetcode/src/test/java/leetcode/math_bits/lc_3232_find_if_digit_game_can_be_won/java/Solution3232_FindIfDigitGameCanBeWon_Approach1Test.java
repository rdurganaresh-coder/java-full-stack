package leetcode.math_bits.lc_3232_find_if_digit_game_can_be_won.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3232_FindIfDigitGameCanBeWon_Approach1}.
 * Problem: Find if Digit Game Can Be Won - https://leetcode.com/problems/find-if-digit-game-can-be-won/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3232_FindIfDigitGameCanBeWon_Approach1Test {

    private final Solution3232_FindIfDigitGameCanBeWon_Approach1 solution = new Solution3232_FindIfDigitGameCanBeWon_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,10]
        // Output: false
        int[] nums = new int[]{1, 2, 3, 4, 10};
        boolean expected = false;

        boolean actual = solution.canAliceWin(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5,14]
        // Output: true
        int[] nums = new int[]{1, 2, 3, 4, 5, 14};
        boolean expected = true;

        boolean actual = solution.canAliceWin(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,5,5,25]
        // Output: true
        int[] nums = new int[]{5, 5, 5, 25};
        boolean expected = true;

        boolean actual = solution.canAliceWin(nums);

        assertEquals(expected, actual);
    }
}
