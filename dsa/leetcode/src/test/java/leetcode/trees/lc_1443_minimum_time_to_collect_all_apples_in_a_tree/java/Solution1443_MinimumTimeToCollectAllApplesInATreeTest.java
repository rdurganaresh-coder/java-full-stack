package leetcode.trees.lc_1443_minimum_time_to_collect_all_apples_in_a_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1443_MinimumTimeToCollectAllApplesInATree}.
 * Problem: Minimum Time to Collect All Apples in a Tree - https://leetcode.com/problems/minimum-time-to-collect-all-apples-in-a-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1443_MinimumTimeToCollectAllApplesInATreeTest {

    private final Solution1443_MinimumTimeToCollectAllApplesInATree solution = new Solution1443_MinimumTimeToCollectAllApplesInATree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,true,false,true,true,false]
        // Output: 8
        int n = 7;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 4}, {1, 5}, {2, 3}, {2, 6}};
        List<Boolean> hasApple = new ArrayList<>(List.of(false, false, true, false, true, true, false));
        int expected = 8;

        int actual = solution.minTime(n, edges, hasApple);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,true,false,false,true,false]
        // Output: 6
        int n = 7;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 4}, {1, 5}, {2, 3}, {2, 6}};
        List<Boolean> hasApple = new ArrayList<>(List.of(false, false, true, false, false, true, false));
        int expected = 6;

        int actual = solution.minTime(n, edges, hasApple);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,false,false,false,false,false]
        // Output: 0
        int n = 7;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 4}, {1, 5}, {2, 3}, {2, 6}};
        List<Boolean> hasApple = new ArrayList<>(List.of(false, false, false, false, false, false, false));
        int expected = 0;

        int actual = solution.minTime(n, edges, hasApple);

        assertEquals(expected, actual);
    }
}
