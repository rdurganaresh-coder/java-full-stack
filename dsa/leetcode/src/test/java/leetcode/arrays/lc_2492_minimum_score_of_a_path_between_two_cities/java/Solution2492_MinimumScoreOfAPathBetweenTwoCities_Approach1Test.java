package leetcode.arrays.lc_2492_minimum_score_of_a_path_between_two_cities.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1}.
 * Problem: Minimum Score of a Path Between Two Cities - https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1Test {

    private final Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1 solution = new Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, roads = [[1,2,9],[2,3,6],[2,4,5],[1,4,7]]
        // Output: 5
        int n = 4;
        int[][] roads = new int[][]{{1, 2, 9}, {2, 3, 6}, {2, 4, 5}, {1, 4, 7}};
        int expected = 5;

        int actual = solution.minScore(n, roads);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, roads = [[1,2,2],[1,3,4],[3,4,7]]
        // Output: 2
        int n = 4;
        int[][] roads = new int[][]{{1, 2, 2}, {1, 3, 4}, {3, 4, 7}};
        int expected = 2;

        int actual = solution.minScore(n, roads);

        assertEquals(expected, actual);
    }
}
