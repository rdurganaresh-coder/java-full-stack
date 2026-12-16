package leetcode.arrays.lc_1971_find_if_path_exists_in_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1971_FindIfPathExistsInGraph}.
 * Problem: Find if Path Exists in Graph - https://leetcode.com/problems/find-if-path-exists-in-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1971_FindIfPathExistsInGraphTest {

    private final Solution1971_FindIfPathExistsInGraph solution = new Solution1971_FindIfPathExistsInGraph();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
        // Output: true
        int n = 3;
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {2, 0}};
        int source = 0;
        int destination = 2;
        boolean expected = true;

        boolean actual = solution.validPath(n, edges, source, destination);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]], source = 0, destination = 5
        // Output: false
        int n = 6;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {3, 5}, {5, 4}, {4, 3}};
        int source = 0;
        int destination = 5;
        boolean expected = false;

        boolean actual = solution.validPath(n, edges, source, destination);

        assertEquals(expected, actual);
    }
}
