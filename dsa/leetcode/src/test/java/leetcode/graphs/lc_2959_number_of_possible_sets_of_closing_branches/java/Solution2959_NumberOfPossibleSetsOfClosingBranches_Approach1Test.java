package leetcode.graphs.lc_2959_number_of_possible_sets_of_closing_branches.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1}.
 * Problem: Number of Possible Sets of Closing Branches - https://leetcode.com/problems/number-of-possible-sets-of-closing-branches/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1Test {

    private final Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1 solution = new Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, maxDistance = 5, roads = [[0,1,2],[1,2,10],[0,2,10]]
        // Output: 5
        int a = 3;
        int maxDistance = 5;
        int[][] roads = new int[][]{{0, 1, 2}, {1, 2, 10}, {0, 2, 10}};
        int expected = 5;

        int actual = solution.numberOfSets(a, maxDistance, roads);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, maxDistance = 5, roads = [[0,1,20],[0,1,10],[1,2,2],[0,2,2]]
        // Output: 7
        int a = 3;
        int maxDistance = 5;
        int[][] roads = new int[][]{{0, 1, 20}, {0, 1, 10}, {1, 2, 2}, {0, 2, 2}};
        int expected = 7;

        int actual = solution.numberOfSets(a, maxDistance, roads);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 1, maxDistance = 10, roads = []
        // Output: 2
        int a = 1;
        int maxDistance = 10;
        int[][] roads = new int[][]{};
        int expected = 2;

        int actual = solution.numberOfSets(a, maxDistance, roads);

        assertEquals(expected, actual);
    }
}
