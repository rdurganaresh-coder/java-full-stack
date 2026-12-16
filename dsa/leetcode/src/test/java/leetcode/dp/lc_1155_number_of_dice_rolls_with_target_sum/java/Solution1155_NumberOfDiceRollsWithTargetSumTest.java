package leetcode.dp.lc_1155_number_of_dice_rolls_with_target_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1155_NumberOfDiceRollsWithTargetSum}.
 * Problem: Number of Dice Rolls With Target Sum - https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1155_NumberOfDiceRollsWithTargetSumTest {

    private final Solution1155_NumberOfDiceRollsWithTargetSum solution = new Solution1155_NumberOfDiceRollsWithTargetSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1, k = 6, target = 3
        // Output: 1
        int n = 1;
        int k = 6;
        int target = 3;
        int expected = 1;

        int actual = solution.numRollsToTarget(n, k, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, k = 6, target = 7
        // Output: 6
        int n = 2;
        int k = 6;
        int target = 7;
        int expected = 6;

        int actual = solution.numRollsToTarget(n, k, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 30, k = 30, target = 500
        // Output: 222616187
        int n = 30;
        int k = 30;
        int target = 500;
        int expected = 222616187;

        int actual = solution.numRollsToTarget(n, k, target);

        assertEquals(expected, actual);
    }
}
