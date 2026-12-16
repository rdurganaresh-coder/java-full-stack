package leetcode.heaps.lc_0621_task_scheduler.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0621_TaskScheduler_Approach1}.
 * Problem: Task Scheduler - https://leetcode.com/problems/task-scheduler/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0621_TaskScheduler_Approach1Test {

    private final Solution0621_TaskScheduler_Approach1 solution = new Solution0621_TaskScheduler_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tasks = ["A","A","A","B","B","B"], n = 2
        // Output: 8
        char[] tasks = new char[]{'A', 'A', 'A', 'B', 'B', 'B'};
        int n = 2;
        int expected = 8;

        int actual = solution.leastInterval(tasks, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tasks = ["A","C","A","B","D","B"], n = 1
        // Output: 6
        char[] tasks = new char[]{'A', 'C', 'A', 'B', 'D', 'B'};
        int n = 1;
        int expected = 6;

        int actual = solution.leastInterval(tasks, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  tasks = ["A","A","A", "B","B","B"], n = 3
        // Output: 10
        char[] tasks = new char[]{'A', 'A', 'A', 'B', 'B', 'B'};
        int n = 3;
        int expected = 10;

        int actual = solution.leastInterval(tasks, n);

        assertEquals(expected, actual);
    }
}
