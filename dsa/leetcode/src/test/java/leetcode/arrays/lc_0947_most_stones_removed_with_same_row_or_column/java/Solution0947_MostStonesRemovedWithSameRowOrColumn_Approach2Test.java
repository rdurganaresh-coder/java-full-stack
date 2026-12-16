package leetcode.arrays.lc_0947_most_stones_removed_with_same_row_or_column.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2}.
 * Problem: Most Stones Removed with Same Row or Column - https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2Test {

    private final Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2 solution = new Solution0947_MostStonesRemovedWithSameRowOrColumn_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stones = [[0,0],[0,1],[1,0],[1,2],[2,1],[2,2]]
        // Output: 5
        int[][] stones = new int[][]{{0, 0}, {0, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 2}};
        int expected = 5;

        int actual = solution.removeStones(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stones = [[0,0],[0,2],[1,1],[2,0],[2,2]]
        // Output: 3
        int[][] stones = new int[][]{{0, 0}, {0, 2}, {1, 1}, {2, 0}, {2, 2}};
        int expected = 3;

        int actual = solution.removeStones(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  stones = [[0,0]]
        // Output: 0
        int[][] stones = new int[][]{{0, 0}};
        int expected = 0;

        int actual = solution.removeStones(stones);

        assertEquals(expected, actual);
    }
}
