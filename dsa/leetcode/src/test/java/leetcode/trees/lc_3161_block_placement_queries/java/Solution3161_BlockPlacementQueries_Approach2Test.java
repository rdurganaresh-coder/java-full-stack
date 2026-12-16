package leetcode.trees.lc_3161_block_placement_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3161_BlockPlacementQueries_Approach2}.
 * Problem: Block Placement Queries - https://leetcode.com/problems/block-placement-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3161_BlockPlacementQueries_Approach2Test {

    private final Solution3161_BlockPlacementQueries_Approach2 solution = new Solution3161_BlockPlacementQueries_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queries = [[1,2],[2,3,3],[2,3,1],[2,2,2]]
        // Output: [false,true,true]
        int[][] queries = new int[][]{{1, 2}, {2, 3, 3}, {2, 3, 1}, {2, 2, 2}};
        List<Boolean> expected = List.of(false, true, true);

        List<Boolean> actual = solution.getResults(queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queries = [[1,7],[2,7,6],[1,2],[2,7,5],[2,7,6]]
        // Output: [true,true,false]
        int[][] queries = new int[][]{{1, 7}, {2, 7, 6}, {1, 2}, {2, 7, 5}, {2, 7, 6}};
        List<Boolean> expected = List.of(true, true, false);

        List<Boolean> actual = solution.getResults(queries);

        assertEquals(expected, actual);
    }
}
