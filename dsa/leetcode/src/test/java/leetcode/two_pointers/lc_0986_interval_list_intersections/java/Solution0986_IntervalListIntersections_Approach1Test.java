package leetcode.two_pointers.lc_0986_interval_list_intersections.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0986_IntervalListIntersections_Approach1}.
 * Problem: Interval List Intersections - https://leetcode.com/problems/interval-list-intersections/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0986_IntervalListIntersections_Approach1Test {

    private final Solution0986_IntervalListIntersections_Approach1 solution = new Solution0986_IntervalListIntersections_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  firstList = [[0,2],[5,10],[13,23],[24,25]], secondList = [[1,5],[8,12],[15,24],[25,26]]
        // Output: [[1,2],[5,5],[8,10],[15,23],[24,24],[25,25]]
        int[][] firstList = new int[][]{{0, 2}, {5, 10}, {13, 23}, {24, 25}};
        int[][] secondList = new int[][]{{1, 5}, {8, 12}, {15, 24}, {25, 26}};
        int[][] expected = new int[][]{{1, 2}, {5, 5}, {8, 10}, {15, 23}, {24, 24}, {25, 25}};

        int[][] actual = solution.intervalIntersection(firstList, secondList);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  firstList = [[1,3],[5,9]], secondList = []
        // Output: []
        int[][] firstList = new int[][]{{1, 3}, {5, 9}};
        int[][] secondList = new int[][]{};
        int[][] expected = new int[][]{};

        int[][] actual = solution.intervalIntersection(firstList, secondList);

        assertArrayEquals(expected, actual);
    }
}
