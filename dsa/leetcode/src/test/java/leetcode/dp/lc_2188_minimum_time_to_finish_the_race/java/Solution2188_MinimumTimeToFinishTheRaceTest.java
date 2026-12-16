package leetcode.dp.lc_2188_minimum_time_to_finish_the_race.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2188_MinimumTimeToFinishTheRace}.
 * Problem: Minimum Time to Finish the Race - https://leetcode.com/problems/minimum-time-to-finish-the-race/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2188_MinimumTimeToFinishTheRaceTest {

    private final Solution2188_MinimumTimeToFinishTheRace solution = new Solution2188_MinimumTimeToFinishTheRace();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tires = [[2,3],[3,4]], changeTime = 5, numLaps = 4
        // Output: 21
        int[][] tires = new int[][]{{2, 3}, {3, 4}};
        int changeTime = 5;
        int numLaps = 4;
        int expected = 21;

        int actual = solution.minimumFinishTime(tires, changeTime, numLaps);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tires = [[1,10],[2,2],[3,4]], changeTime = 6, numLaps = 5
        // Output: 25
        int[][] tires = new int[][]{{1, 10}, {2, 2}, {3, 4}};
        int changeTime = 6;
        int numLaps = 5;
        int expected = 25;

        int actual = solution.minimumFinishTime(tires, changeTime, numLaps);

        assertEquals(expected, actual);
    }
}
