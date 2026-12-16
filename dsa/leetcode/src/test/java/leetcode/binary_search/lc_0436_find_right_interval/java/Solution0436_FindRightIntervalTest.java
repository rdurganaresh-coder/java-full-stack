package leetcode.binary_search.lc_0436_find_right_interval.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0436_FindRightInterval}.
 * Problem: Find Right Interval - https://leetcode.com/problems/find-right-interval/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0436_FindRightIntervalTest {

    private final Solution0436_FindRightInterval solution = new Solution0436_FindRightInterval();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  intervals = [[1,2]]
        // Output: [-1]
        int[][] intervals = new int[][]{{1, 2}};
        int[] expected = new int[]{-1};

        int[] actual = solution.findRightInterval(intervals);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  intervals = [[3,4],[2,3],[1,2]]
        // Output: [-1,0,1]
        int[][] intervals = new int[][]{{3, 4}, {2, 3}, {1, 2}};
        int[] expected = new int[]{-1, 0, 1};

        int[] actual = solution.findRightInterval(intervals);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  intervals = [[1,4],[2,3],[3,4]]
        // Output: [-1,2,-1]
        int[][] intervals = new int[][]{{1, 4}, {2, 3}, {3, 4}};
        int[] expected = new int[]{-1, 2, -1};

        int[] actual = solution.findRightInterval(intervals);

        assertArrayEquals(expected, actual);
    }
}
