package leetcode.math_bits.lc_1217_minimum_cost_to_move_chips_to_the_same_position.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1217_MinimumCostToMoveChipsToTheSamePosition}.
 * Problem: Minimum Cost to Move Chips to The Same Position - https://leetcode.com/problems/minimum-cost-to-move-chips-to-the-same-position/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1217_MinimumCostToMoveChipsToTheSamePositionTest {

    private final Solution1217_MinimumCostToMoveChipsToTheSamePosition solution = new Solution1217_MinimumCostToMoveChipsToTheSamePosition();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  position = [1,2,3]
        // Output: 1
        int[] position = new int[]{1, 2, 3};
        int expected = 1;

        int actual = solution.minCostToMoveChips(position);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  position = [2,2,2,3,3]
        // Output: 2
        int[] position = new int[]{2, 2, 2, 3, 3};
        int expected = 2;

        int actual = solution.minCostToMoveChips(position);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  position = [1,1000000000]
        // Output: 1
        int[] position = new int[]{1, 1000000000};
        int expected = 1;

        int actual = solution.minCostToMoveChips(position);

        assertEquals(expected, actual);
    }
}
