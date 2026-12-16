package leetcode.binary_search.lc_1847_closest_room.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1847_ClosestRoom}.
 * Problem: Closest Room - https://leetcode.com/problems/closest-room/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1847_ClosestRoomTest {

    private final Solution1847_ClosestRoom solution = new Solution1847_ClosestRoom();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rooms = [[2,2],[1,2],[3,2]], queries = [[3,1],[3,3],[5,2]]
        // Output: [3,-1,3]
        int[][] rooms = new int[][]{{2, 2}, {1, 2}, {3, 2}};
        int[][] queries = new int[][]{{3, 1}, {3, 3}, {5, 2}};
        int[] expected = new int[]{3, -1, 3};

        int[] actual = solution.closestRoom(rooms, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rooms = [[1,4],[2,3],[3,5],[4,1],[5,2]], queries = [[2,3],[2,4],[2,5]]
        // Output: [2,1,3]
        int[][] rooms = new int[][]{{1, 4}, {2, 3}, {3, 5}, {4, 1}, {5, 2}};
        int[][] queries = new int[][]{{2, 3}, {2, 4}, {2, 5}};
        int[] expected = new int[]{2, 1, 3};

        int[] actual = solution.closestRoom(rooms, queries);

        assertArrayEquals(expected, actual);
    }
}
