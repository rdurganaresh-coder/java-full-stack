package leetcode.dp.lc_1335_minimum_difficulty_of_a_job_schedule.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1335_MinimumDifficultyOfAJobSchedule}.
 * Problem: Minimum Difficulty of a Job Schedule - https://leetcode.com/problems/minimum-difficulty-of-a-job-schedule/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1335_MinimumDifficultyOfAJobScheduleTest {

    private final Solution1335_MinimumDifficultyOfAJobSchedule solution = new Solution1335_MinimumDifficultyOfAJobSchedule();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  jobDifficulty = [6,5,4,3,2,1], d = 2
        // Output: 7
        int[] jobDifficulty = new int[]{6, 5, 4, 3, 2, 1};
        int d = 2;
        int expected = 7;

        int actual = solution.minDifficulty(jobDifficulty, d);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  jobDifficulty = [9,9,9], d = 4
        // Output: -1
        int[] jobDifficulty = new int[]{9, 9, 9};
        int d = 4;
        int expected = -1;

        int actual = solution.minDifficulty(jobDifficulty, d);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  jobDifficulty = [1,1,1], d = 3
        // Output: 3
        int[] jobDifficulty = new int[]{1, 1, 1};
        int d = 3;
        int expected = 3;

        int actual = solution.minDifficulty(jobDifficulty, d);

        assertEquals(expected, actual);
    }
}
