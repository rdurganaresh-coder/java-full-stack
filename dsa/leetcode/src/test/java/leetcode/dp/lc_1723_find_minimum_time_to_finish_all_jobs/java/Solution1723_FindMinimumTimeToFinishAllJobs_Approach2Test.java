package leetcode.dp.lc_1723_find_minimum_time_to_finish_all_jobs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1723_FindMinimumTimeToFinishAllJobs_Approach2}.
 * Problem: Find Minimum Time to Finish All Jobs - https://leetcode.com/problems/find-minimum-time-to-finish-all-jobs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1723_FindMinimumTimeToFinishAllJobs_Approach2Test {

    private final Solution1723_FindMinimumTimeToFinishAllJobs_Approach2 solution = new Solution1723_FindMinimumTimeToFinishAllJobs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  jobs = [3,2,3], k = 3
        // Output: 3
        int[] jobs = new int[]{3, 2, 3};
        int k = 3;
        int expected = 3;

        int actual = solution.minimumTimeRequired(jobs, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  jobs = [1,2,4,7,8], k = 2
        // Output: 11
        int[] jobs = new int[]{1, 2, 4, 7, 8};
        int k = 2;
        int expected = 11;

        int actual = solution.minimumTimeRequired(jobs, k);

        assertEquals(expected, actual);
    }
}
