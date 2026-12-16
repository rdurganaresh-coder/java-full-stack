package leetcode.graphs.lc_1334_find_the_city_with_the_smallest_number_of_neighbors_at_a_thres.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2}.
 * Problem: Find the City With the Smallest Number of Neighbors at a Threshold Distance - https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2Test {

    private final Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2 solution = new Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], distanceThreshold = 4
        // Output: 3
        int n = 4;
        int[][] edges = new int[][]{{0, 1, 3}, {1, 2, 1}, {1, 3, 4}, {2, 3, 1}};
        int distanceThreshold = 4;
        int expected = 3;

        int actual = solution.findTheCity(n, edges, distanceThreshold);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, edges = [[0,1,2],[0,4,8],[1,2,3],[1,4,2],[2,3,1],[3,4,1]], distanceThreshold = 2
        // Output: 0
        int n = 5;
        int[][] edges = new int[][]{{0, 1, 2}, {0, 4, 8}, {1, 2, 3}, {1, 4, 2}, {2, 3, 1}, {3, 4, 1}};
        int distanceThreshold = 2;
        int expected = 0;

        int actual = solution.findTheCity(n, edges, distanceThreshold);

        assertEquals(expected, actual);
    }
}
