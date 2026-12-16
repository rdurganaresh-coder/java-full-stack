package leetcode.arrays.lc_0757_set_intersection_size_at_least_two.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0757_SetIntersectionSizeAtLeastTwo_Approach3}.
 * Problem: Set Intersection Size At Least Two - https://leetcode.com/problems/set-intersection-size-at-least-two/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0757_SetIntersectionSizeAtLeastTwo_Approach3Test {

    private final Solution0757_SetIntersectionSizeAtLeastTwo_Approach3 solution = new Solution0757_SetIntersectionSizeAtLeastTwo_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  intervals = [[1,3],[3,7],[8,9]]
        // Output: 5
        int[][] intervals = new int[][]{{1, 3}, {3, 7}, {8, 9}};
        int expected = 5;

        int actual = solution.intersectionSizeTwo(intervals);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  intervals = [[1,3],[1,4],[2,5],[3,5]]
        // Output: 3
        int[][] intervals = new int[][]{{1, 3}, {1, 4}, {2, 5}, {3, 5}};
        int expected = 3;

        int actual = solution.intersectionSizeTwo(intervals);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  intervals = [[1,2],[2,3],[2,4],[4,5]]
        // Output: 5
        int[][] intervals = new int[][]{{1, 2}, {2, 3}, {2, 4}, {4, 5}};
        int expected = 5;

        int actual = solution.intersectionSizeTwo(intervals);

        assertEquals(expected, actual);
    }
}
