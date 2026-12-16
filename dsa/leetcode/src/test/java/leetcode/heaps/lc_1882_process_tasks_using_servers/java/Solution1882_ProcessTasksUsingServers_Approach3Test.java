package leetcode.heaps.lc_1882_process_tasks_using_servers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1882_ProcessTasksUsingServers_Approach3}.
 * Problem: Process Tasks Using Servers - https://leetcode.com/problems/process-tasks-using-servers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1882_ProcessTasksUsingServers_Approach3Test {

    private final Solution1882_ProcessTasksUsingServers_Approach3 solution = new Solution1882_ProcessTasksUsingServers_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  servers = [3,3,2], tasks = [1,2,3,2,1,2]
        // Output: [2,2,0,2,1,2]
        int[] servers = new int[]{3, 3, 2};
        int[] tasks = new int[]{1, 2, 3, 2, 1, 2};
        int[] expected = new int[]{2, 2, 0, 2, 1, 2};

        int[] actual = solution.assignTasks(servers, tasks);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  servers = [5,1,4,3,2], tasks = [2,1,2,4,5,2,1]
        // Output: [1,4,1,4,1,3,2]
        int[] servers = new int[]{5, 1, 4, 3, 2};
        int[] tasks = new int[]{2, 1, 2, 4, 5, 2, 1};
        int[] expected = new int[]{1, 4, 1, 4, 1, 3, 2};

        int[] actual = solution.assignTasks(servers, tasks);

        assertArrayEquals(expected, actual);
    }
}
