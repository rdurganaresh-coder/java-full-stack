package leetcode.trees.lc_1376_time_needed_to_inform_all_employees.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1376_TimeNeededToInformAllEmployees}.
 * Problem: Time Needed to Inform All Employees - https://leetcode.com/problems/time-needed-to-inform-all-employees/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1376_TimeNeededToInformAllEmployeesTest {

    private final Solution1376_TimeNeededToInformAllEmployees solution = new Solution1376_TimeNeededToInformAllEmployees();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1, headID = 0, manager = [-1], informTime = [0]
        // Output: 0
        int n = 1;
        int headID = 0;
        int[] manager = new int[]{-1};
        int[] informTime = new int[]{0};
        int expected = 0;

        int actual = solution.numOfMinutes(n, headID, manager, informTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, headID = 2, manager = [2,2,-1,2,2,2], informTime = [0,0,1,0,0,0]
        // Output: 1
        int n = 6;
        int headID = 2;
        int[] manager = new int[]{2, 2, -1, 2, 2, 2};
        int[] informTime = new int[]{0, 0, 1, 0, 0, 0};
        int expected = 1;

        int actual = solution.numOfMinutes(n, headID, manager, informTime);

        assertEquals(expected, actual);
    }
}
