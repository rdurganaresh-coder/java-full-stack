package leetcode.trees.lc_0218_the_skyline_problem.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0218_TheSkylineProblem}.
 * Problem: The Skyline Problem - https://leetcode.com/problems/the-skyline-problem/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0218_TheSkylineProblemTest {

    private final Solution0218_TheSkylineProblem solution = new Solution0218_TheSkylineProblem();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  buildings = [[2,9,10],[3,7,15],[5,12,12],[15,20,10],[19,24,8]]
        // Output: [[2,10],[3,15],[7,12],[12,0],[15,10],[20,8],[24,0]]
        int[][] buildings = new int[][]{{2, 9, 10}, {3, 7, 15}, {5, 12, 12}, {15, 20, 10}, {19, 24, 8}};
        List<List<Integer>> expected = List.of(List.of(2, 10), List.of(3, 15), List.of(7, 12), List.of(12, 0), List.of(15, 10), List.of(20, 8), List.of(24, 0));

        List<List<Integer>> actual = solution.getSkyline(buildings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  buildings = [[0,2,3],[2,5,3]]
        // Output: [[0,3],[5,0]]
        int[][] buildings = new int[][]{{0, 2, 3}, {2, 5, 3}};
        List<List<Integer>> expected = List.of(List.of(0, 3), List.of(5, 0));

        List<List<Integer>> actual = solution.getSkyline(buildings);

        assertEquals(expected, actual);
    }
}
