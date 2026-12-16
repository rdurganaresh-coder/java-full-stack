package leetcode.arrays.lc_2432_the_employee_that_worked_on_the_longest_task.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2432_TheEmployeeThatWorkedOnTheLongestTask}.
 * Problem: The Employee That Worked on the Longest Task - https://leetcode.com/problems/the-employee-that-worked-on-the-longest-task/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2432_TheEmployeeThatWorkedOnTheLongestTaskTest {

    private final Solution2432_TheEmployeeThatWorkedOnTheLongestTask solution = new Solution2432_TheEmployeeThatWorkedOnTheLongestTask();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10, logs = [[0,3],[2,5],[0,9],[1,15]]
        // Output: 1
        int n = 10;
        int[][] logs = new int[][]{{0, 3}, {2, 5}, {0, 9}, {1, 15}};
        int expected = 1;

        int actual = solution.hardestWorker(n, logs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 26, logs = [[1,1],[3,7],[2,12],[7,17]]
        // Output: 3
        int n = 26;
        int[][] logs = new int[][]{{1, 1}, {3, 7}, {2, 12}, {7, 17}};
        int expected = 3;

        int actual = solution.hardestWorker(n, logs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, logs = [[0,10],[1,20]]
        // Output: 0
        int n = 2;
        int[][] logs = new int[][]{{0, 10}, {1, 20}};
        int expected = 0;

        int actual = solution.hardestWorker(n, logs);

        assertEquals(expected, actual);
    }
}
