package leetcode.arrays.lc_1665_minimum_initial_energy_to_finish_tasks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1665_MinimumInitialEnergyToFinishTasks_Approach3}.
 * Problem: Minimum Initial Energy to Finish Tasks - https://leetcode.com/problems/minimum-initial-energy-to-finish-tasks/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1665_MinimumInitialEnergyToFinishTasks_Approach3Test {

    private final Solution1665_MinimumInitialEnergyToFinishTasks_Approach3 solution = new Solution1665_MinimumInitialEnergyToFinishTasks_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tasks = [[1,2],[2,4],[4,8]]
        // Output: 8
        int[][] tasks = new int[][]{{1, 2}, {2, 4}, {4, 8}};
        int expected = 8;

        int actual = solution.minimumEffort(tasks);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tasks = [[1,3],[2,4],[10,11],[10,12],[8,9]]
        // Output: 32
        int[][] tasks = new int[][]{{1, 3}, {2, 4}, {10, 11}, {10, 12}, {8, 9}};
        int expected = 32;

        int actual = solution.minimumEffort(tasks);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  tasks = [[1,7],[2,8],[3,9],[4,10],[5,11],[6,12]]
        // Output: 27
        int[][] tasks = new int[][]{{1, 7}, {2, 8}, {3, 9}, {4, 10}, {5, 11}, {6, 12}};
        int expected = 27;

        int actual = solution.minimumEffort(tasks);

        assertEquals(expected, actual);
    }
}
