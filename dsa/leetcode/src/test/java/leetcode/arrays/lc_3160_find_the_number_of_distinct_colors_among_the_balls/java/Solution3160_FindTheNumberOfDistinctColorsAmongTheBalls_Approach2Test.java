package leetcode.arrays.lc_3160_find_the_number_of_distinct_colors_among_the_balls.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2}.
 * Problem: Find the Number of Distinct Colors Among the Balls - https://leetcode.com/problems/find-the-number-of-distinct-colors-among-the-balls/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2Test {

    private final Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2 solution = new Solution3160_FindTheNumberOfDistinctColorsAmongTheBalls_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  limit = 4, queries = [[1,4],[2,5],[1,3],[3,4]]
        // Output: [1,2,2,3]
        int limit = 4;
        int[][] queries = new int[][]{{1, 4}, {2, 5}, {1, 3}, {3, 4}};
        int[] expected = new int[]{1, 2, 2, 3};

        int[] actual = solution.queryResults(limit, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  limit = 4, queries = [[0,1],[1,2],[2,2],[3,4],[4,5]]
        // Output: [1,2,2,3,4]
        int limit = 4;
        int[][] queries = new int[][]{{0, 1}, {1, 2}, {2, 2}, {3, 4}, {4, 5}};
        int[] expected = new int[]{1, 2, 2, 3, 4};

        int[] actual = solution.queryResults(limit, queries);

        assertArrayEquals(expected, actual);
    }
}
