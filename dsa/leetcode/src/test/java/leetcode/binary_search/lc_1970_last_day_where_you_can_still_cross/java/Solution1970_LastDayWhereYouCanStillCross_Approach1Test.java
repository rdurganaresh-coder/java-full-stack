package leetcode.binary_search.lc_1970_last_day_where_you_can_still_cross.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1970_LastDayWhereYouCanStillCross_Approach1}.
 * Problem: Last Day Where You Can Still Cross - https://leetcode.com/problems/last-day-where-you-can-still-cross/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1970_LastDayWhereYouCanStillCross_Approach1Test {

    private final Solution1970_LastDayWhereYouCanStillCross_Approach1 solution = new Solution1970_LastDayWhereYouCanStillCross_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  row = 2, col = 2, cells = [[1,1],[2,1],[1,2],[2,2]]
        // Output: 2
        int row = 2;
        int col = 2;
        int[][] cells = new int[][]{{1, 1}, {2, 1}, {1, 2}, {2, 2}};
        int expected = 2;

        int actual = solution.latestDayToCross(row, col, cells);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  row = 2, col = 2, cells = [[1,1],[1,2],[2,1],[2,2]]
        // Output: 1
        int row = 2;
        int col = 2;
        int[][] cells = new int[][]{{1, 1}, {1, 2}, {2, 1}, {2, 2}};
        int expected = 1;

        int actual = solution.latestDayToCross(row, col, cells);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  row = 3, col = 3, cells = [[1,2],[2,1],[3,3],[2,2],[1,1],[1,3],[2,3],[3,2],[3,1]]
        // Output: 3
        int row = 3;
        int col = 3;
        int[][] cells = new int[][]{{1, 2}, {2, 1}, {3, 3}, {2, 2}, {1, 1}, {1, 3}, {2, 3}, {3, 2}, {3, 1}};
        int expected = 3;

        int actual = solution.latestDayToCross(row, col, cells);

        assertEquals(expected, actual);
    }
}
