package leetcode.arrays.lc_2365_task_scheduler_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2365_TaskSchedulerIi}.
 * Problem: Task Scheduler II - https://leetcode.com/problems/task-scheduler-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2365_TaskSchedulerIiTest {

    private final Solution2365_TaskSchedulerIi solution = new Solution2365_TaskSchedulerIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tasks = [1,2,1,2,3,1], space = 3
        // Output: 9
        int[] tasks = new int[]{1, 2, 1, 2, 3, 1};
        int space = 3;
        long expected = 9L;

        long actual = solution.taskSchedulerII(tasks, space);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tasks = [5,8,8,5], space = 2
        // Output: 6
        int[] tasks = new int[]{5, 8, 8, 5};
        int space = 2;
        long expected = 6L;

        long actual = solution.taskSchedulerII(tasks, space);

        assertEquals(expected, actual);
    }
}
