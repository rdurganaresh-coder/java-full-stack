package leetcode.trees.lc_1938_maximum_genetic_difference_query.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1938_MaximumGeneticDifferenceQuery_Approach3}.
 * Problem: Maximum Genetic Difference Query - https://leetcode.com/problems/maximum-genetic-difference-query/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1938_MaximumGeneticDifferenceQuery_Approach3Test {

    private final Solution1938_MaximumGeneticDifferenceQuery_Approach3 solution = new Solution1938_MaximumGeneticDifferenceQuery_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  parents = [-1,0,1,1], queries = [[0,2],[3,2],[2,5]]
        // Output: [2,3,7]
        int[] parents = new int[]{-1, 0, 1, 1};
        int[][] queries = new int[][]{{0, 2}, {3, 2}, {2, 5}};
        int[] expected = new int[]{2, 3, 7};

        int[] actual = solution.maxGeneticDifference(parents, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  parents = [3,7,-1,2,0,7,0,2], queries = [[4,6],[1,15],[0,5]]
        // Output: [6,14,7]
        int[] parents = new int[]{3, 7, -1, 2, 0, 7, 0, 2};
        int[][] queries = new int[][]{{4, 6}, {1, 15}, {0, 5}};
        int[] expected = new int[]{6, 14, 7};

        int[] actual = solution.maxGeneticDifference(parents, queries);

        assertArrayEquals(expected, actual);
    }
}
