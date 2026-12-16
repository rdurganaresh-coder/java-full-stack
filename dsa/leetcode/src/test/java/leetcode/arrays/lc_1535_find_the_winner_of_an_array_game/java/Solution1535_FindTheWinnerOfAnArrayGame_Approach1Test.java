package leetcode.arrays.lc_1535_find_the_winner_of_an_array_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1535_FindTheWinnerOfAnArrayGame_Approach1}.
 * Problem: Find the Winner of an Array Game - https://leetcode.com/problems/find-the-winner-of-an-array-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1535_FindTheWinnerOfAnArrayGame_Approach1Test {

    private final Solution1535_FindTheWinnerOfAnArrayGame_Approach1 solution = new Solution1535_FindTheWinnerOfAnArrayGame_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,1,3,5,4,6,7], k = 2
        // Output: 5
        int[] arr = new int[]{2, 1, 3, 5, 4, 6, 7};
        int k = 2;
        int expected = 5;

        int actual = solution.getWinner(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [3,2,1], k = 10
        // Output: 3
        int[] arr = new int[]{3, 2, 1};
        int k = 10;
        int expected = 3;

        int actual = solution.getWinner(arr, k);

        assertEquals(expected, actual);
    }
}
