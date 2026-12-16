package leetcode.dp.lc_1986_minimum_number_of_work_sessions_to_finish_the_tasks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks}.
 * Problem: Minimum Number of Work Sessions to Finish the Tasks - https://leetcode.com/problems/minimum-number-of-work-sessions-to-finish-the-tasks/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasksTest {

    private final Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks solution = new Solution1986_MinimumNumberOfWorkSessionsToFinishTheTasks();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tasks = [1,2,3], sessionTime = 3
        // Output: 2
        int[] tasks = new int[]{1, 2, 3};
        int sessionTime = 3;
        int expected = 2;

        int actual = solution.minSessions(tasks, sessionTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tasks = [3,1,3,1,1], sessionTime = 8
        // Output: 2
        int[] tasks = new int[]{3, 1, 3, 1, 1};
        int sessionTime = 8;
        int expected = 2;

        int actual = solution.minSessions(tasks, sessionTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  tasks = [1,2,3,4,5], sessionTime = 15
        // Output: 1
        int[] tasks = new int[]{1, 2, 3, 4, 5};
        int sessionTime = 15;
        int expected = 1;

        int actual = solution.minSessions(tasks, sessionTime);

        assertEquals(expected, actual);
    }
}
