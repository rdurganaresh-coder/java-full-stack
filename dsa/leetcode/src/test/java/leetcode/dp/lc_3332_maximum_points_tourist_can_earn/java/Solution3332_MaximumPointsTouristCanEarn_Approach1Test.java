package leetcode.dp.lc_3332_maximum_points_tourist_can_earn.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3332_MaximumPointsTouristCanEarn_Approach1}.
 * Problem: Maximum Points Tourist Can Earn - https://leetcode.com/problems/maximum-points-tourist-can-earn/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3332_MaximumPointsTouristCanEarn_Approach1Test {

    private final Solution3332_MaximumPointsTouristCanEarn_Approach1 solution = new Solution3332_MaximumPointsTouristCanEarn_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, k = 1, stayScore = [[2,3]], travelScore = [[0,2],[1,0]]
        // Output: 3
        int n = 2;
        int k = 1;
        int[][] stayScore = new int[][]{{2, 3}};
        int[][] travelScore = new int[][]{{0, 2}, {1, 0}};
        int expected = 3;

        int actual = solution.maxScore(n, k, stayScore, travelScore);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, k = 2, stayScore = [[3,4,2],[2,1,2]], travelScore = [[0,2,1],[2,0,4],[3,2,0]]
        // Output: 8
        int n = 3;
        int k = 2;
        int[][] stayScore = new int[][]{{3, 4, 2}, {2, 1, 2}};
        int[][] travelScore = new int[][]{{0, 2, 1}, {2, 0, 4}, {3, 2, 0}};
        int expected = 8;

        int actual = solution.maxScore(n, k, stayScore, travelScore);

        assertEquals(expected, actual);
    }
}
