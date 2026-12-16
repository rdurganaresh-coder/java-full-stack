package leetcode.heaps.lc_1631_path_with_minimum_effort.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1631_PathWithMinimumEffort}.
 * Problem: Path With Minimum Effort - https://leetcode.com/problems/path-with-minimum-effort/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1631_PathWithMinimumEffortTest {

    private final Solution1631_PathWithMinimumEffort solution = new Solution1631_PathWithMinimumEffort();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  heights = [[1,2,2],[3,8,2],[5,3,5]]
        // Output: 2
        int[][] heights = new int[][]{{1, 2, 2}, {3, 8, 2}, {5, 3, 5}};
        int expected = 2;

        int actual = solution.minimumEffortPath(heights);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  heights = [[1,2,3],[3,8,4],[5,3,5]]
        // Output: 1
        int[][] heights = new int[][]{{1, 2, 3}, {3, 8, 4}, {5, 3, 5}};
        int expected = 1;

        int actual = solution.minimumEffortPath(heights);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  heights = [[1,2,1,1,1],[1,2,1,2,1],[1,2,1,2,1],[1,2,1,2,1],[1,1,1,2,1]]
        // Output: 0
        int[][] heights = new int[][]{{1, 2, 1, 1, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 1, 1, 2, 1}};
        int expected = 0;

        int actual = solution.minimumEffortPath(heights);

        assertEquals(expected, actual);
    }
}
