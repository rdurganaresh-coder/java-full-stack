package leetcode.arrays.lc_2244_minimum_rounds_to_complete_all_tasks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2244_MinimumRoundsToCompleteAllTasks}.
 * Problem: Minimum Rounds to Complete All Tasks - https://leetcode.com/problems/minimum-rounds-to-complete-all-tasks/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2244_MinimumRoundsToCompleteAllTasksTest {

    private final Solution2244_MinimumRoundsToCompleteAllTasks solution = new Solution2244_MinimumRoundsToCompleteAllTasks();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tasks = [2,2,3,3,2,4,4,4,4,4]
        // Output: 4
        int[] tasks = new int[]{2, 2, 3, 3, 2, 4, 4, 4, 4, 4};
        int expected = 4;

        int actual = solution.minimumRounds(tasks);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tasks = [2,3,3]
        // Output: -1
        int[] tasks = new int[]{2, 3, 3};
        int expected = -1;

        int actual = solution.minimumRounds(tasks);

        assertEquals(expected, actual);
    }
}
