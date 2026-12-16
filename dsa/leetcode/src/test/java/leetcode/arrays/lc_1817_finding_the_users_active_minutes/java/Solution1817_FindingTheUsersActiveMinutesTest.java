package leetcode.arrays.lc_1817_finding_the_users_active_minutes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1817_FindingTheUsersActiveMinutes}.
 * Problem: Finding the Users Active Minutes - https://leetcode.com/problems/finding-the-users-active-minutes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1817_FindingTheUsersActiveMinutesTest {

    private final Solution1817_FindingTheUsersActiveMinutes solution = new Solution1817_FindingTheUsersActiveMinutes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  logs = [[0,5],[1,2],[0,2],[0,5],[1,3]], k = 5
        // Output: [0,2,0,0,0]
        int[][] logs = new int[][]{{0, 5}, {1, 2}, {0, 2}, {0, 5}, {1, 3}};
        int k = 5;
        int[] expected = new int[]{0, 2, 0, 0, 0};

        int[] actual = solution.findingUsersActiveMinutes(logs, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  logs = [[1,1],[2,2],[2,3]], k = 4
        // Output: [1,1,0,0]
        int[][] logs = new int[][]{{1, 1}, {2, 2}, {2, 3}};
        int k = 4;
        int[] expected = new int[]{1, 1, 0, 0};

        int[] actual = solution.findingUsersActiveMinutes(logs, k);

        assertArrayEquals(expected, actual);
    }
}
