package leetcode.stacks_queues.lc_2071_maximum_number_of_tasks_you_can_assign.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1}.
 * Problem: Maximum Number of Tasks You Can Assign - https://leetcode.com/problems/maximum-number-of-tasks-you-can-assign/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1Test {

    private final Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1 solution = new Solution2071_MaximumNumberOfTasksYouCanAssign_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tasks = [3,2,1], workers = [0,3,3], pills = 1, strength = 1
        // Output: 3
        int[] tasks = new int[]{3, 2, 1};
        int[] workers = new int[]{0, 3, 3};
        int pills = 1;
        int strength = 1;
        int expected = 3;

        int actual = solution.maxTaskAssign(tasks, workers, pills, strength);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tasks = [5,4], workers = [0,0,0], pills = 1, strength = 5
        // Output: 1
        int[] tasks = new int[]{5, 4};
        int[] workers = new int[]{0, 0, 0};
        int pills = 1;
        int strength = 5;
        int expected = 1;

        int actual = solution.maxTaskAssign(tasks, workers, pills, strength);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  tasks = [10,15,30], workers = [0,10,10,10,10], pills = 3, strength = 10
        // Output: 2
        int[] tasks = new int[]{10, 15, 30};
        int[] workers = new int[]{0, 10, 10, 10, 10};
        int pills = 3;
        int strength = 10;
        int expected = 2;

        int actual = solution.maxTaskAssign(tasks, workers, pills, strength);

        assertEquals(expected, actual);
    }
}
