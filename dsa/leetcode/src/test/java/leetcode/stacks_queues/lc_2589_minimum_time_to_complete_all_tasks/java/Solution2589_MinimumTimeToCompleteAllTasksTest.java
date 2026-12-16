package leetcode.stacks_queues.lc_2589_minimum_time_to_complete_all_tasks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2589_MinimumTimeToCompleteAllTasks}.
 * Problem: Minimum Time to Complete All Tasks - https://leetcode.com/problems/minimum-time-to-complete-all-tasks/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2589_MinimumTimeToCompleteAllTasksTest {

    private final Solution2589_MinimumTimeToCompleteAllTasks solution = new Solution2589_MinimumTimeToCompleteAllTasks();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tasks = [[2,3,1],[4,5,1],[1,5,2]]
        // Output: 2
        int[][] tasks = new int[][]{{2, 3, 1}, {4, 5, 1}, {1, 5, 2}};
        int expected = 2;

        int actual = solution.findMinimumTime(tasks);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tasks = [[1,3,2],[2,5,3],[5,6,2]]
        // Output: 4
        int[][] tasks = new int[][]{{1, 3, 2}, {2, 5, 3}, {5, 6, 2}};
        int expected = 4;

        int actual = solution.findMinimumTime(tasks);

        assertEquals(expected, actual);
    }
}
