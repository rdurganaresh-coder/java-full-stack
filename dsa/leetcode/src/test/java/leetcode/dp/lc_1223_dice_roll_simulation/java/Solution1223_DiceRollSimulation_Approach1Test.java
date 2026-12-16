package leetcode.dp.lc_1223_dice_roll_simulation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1223_DiceRollSimulation_Approach1}.
 * Problem: Dice Roll Simulation - https://leetcode.com/problems/dice-roll-simulation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1223_DiceRollSimulation_Approach1Test {

    private final Solution1223_DiceRollSimulation_Approach1 solution = new Solution1223_DiceRollSimulation_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, rollMax = [1,1,2,2,2,3]
        // Output: 34
        int n = 2;
        int[] rollMax = new int[]{1, 1, 2, 2, 2, 3};
        int expected = 34;

        int actual = solution.dieSimulator(n, rollMax);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, rollMax = [1,1,1,1,1,1]
        // Output: 30
        int n = 2;
        int[] rollMax = new int[]{1, 1, 1, 1, 1, 1};
        int expected = 30;

        int actual = solution.dieSimulator(n, rollMax);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, rollMax = [1,1,1,2,2,3]
        // Output: 181
        int n = 3;
        int[] rollMax = new int[]{1, 1, 1, 2, 2, 3};
        int expected = 181;

        int actual = solution.dieSimulator(n, rollMax);

        assertEquals(expected, actual);
    }
}
