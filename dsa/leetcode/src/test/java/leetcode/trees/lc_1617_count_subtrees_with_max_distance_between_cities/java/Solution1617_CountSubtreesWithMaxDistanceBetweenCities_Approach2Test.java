package leetcode.trees.lc_1617_count_subtrees_with_max_distance_between_cities.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2}.
 * Problem: Count Subtrees With Max Distance Between Cities - https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2Test {

    private final Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2 solution = new Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, edges = [[1,2],[2,3],[2,4]]
        // Output: [3,4,0]
        int n = 4;
        int[][] edges = new int[][]{{1, 2}, {2, 3}, {2, 4}};
        int[] expected = new int[]{3, 4, 0};

        int[] actual = solution.countSubgraphsForEachDiameter(n, edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, edges = [[1,2]]
        // Output: [1]
        int n = 2;
        int[][] edges = new int[][]{{1, 2}};
        int[] expected = new int[]{1};

        int[] actual = solution.countSubgraphsForEachDiameter(n, edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, edges = [[1,2],[2,3]]
        // Output: [2,1]
        int n = 3;
        int[][] edges = new int[][]{{1, 2}, {2, 3}};
        int[] expected = new int[]{2, 1};

        int[] actual = solution.countSubgraphsForEachDiameter(n, edges);

        assertArrayEquals(expected, actual);
    }
}
