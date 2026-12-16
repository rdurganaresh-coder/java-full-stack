package leetcode.dp.lc_1235_maximum_profit_in_job_scheduling.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1235_MaximumProfitInJobScheduling}.
 * Problem: Maximum Profit in Job Scheduling - https://leetcode.com/problems/maximum-profit-in-job-scheduling/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1235_MaximumProfitInJobSchedulingTest {

    private final Solution1235_MaximumProfitInJobScheduling solution = new Solution1235_MaximumProfitInJobScheduling();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  startTime = [1,2,3,3], endTime = [3,4,5,6], profit = [50,10,40,70]
        // Output: 120
        int[] startTime = new int[]{1, 2, 3, 3};
        int[] endTime = new int[]{3, 4, 5, 6};
        int[] profit = new int[]{50, 10, 40, 70};
        int expected = 120;

        int actual = solution.jobScheduling(startTime, endTime, profit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  startTime = [1,2,3,4,6], endTime = [3,5,10,6,9], profit = [20,20,100,70,60]
        // Output: 150
        int[] startTime = new int[]{1, 2, 3, 4, 6};
        int[] endTime = new int[]{3, 5, 10, 6, 9};
        int[] profit = new int[]{20, 20, 100, 70, 60};
        int expected = 150;

        int actual = solution.jobScheduling(startTime, endTime, profit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  startTime = [1,1,1], endTime = [2,3,4], profit = [5,6,4]
        // Output: 6
        int[] startTime = new int[]{1, 1, 1};
        int[] endTime = new int[]{2, 3, 4};
        int[] profit = new int[]{5, 6, 4};
        int expected = 6;

        int actual = solution.jobScheduling(startTime, endTime, profit);

        assertEquals(expected, actual);
    }
}
