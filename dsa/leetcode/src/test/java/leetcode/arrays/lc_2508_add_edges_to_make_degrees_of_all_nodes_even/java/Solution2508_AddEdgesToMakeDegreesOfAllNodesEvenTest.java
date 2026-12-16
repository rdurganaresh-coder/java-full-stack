package leetcode.arrays.lc_2508_add_edges_to_make_degrees_of_all_nodes_even.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2508_AddEdgesToMakeDegreesOfAllNodesEven}.
 * Problem: Add Edges to Make Degrees of All Nodes Even - https://leetcode.com/problems/add-edges-to-make-degrees-of-all-nodes-even/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2508_AddEdgesToMakeDegreesOfAllNodesEvenTest {

    private final Solution2508_AddEdgesToMakeDegreesOfAllNodesEven solution = new Solution2508_AddEdgesToMakeDegreesOfAllNodesEven();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, edges = [[1,2],[2,3],[3,4],[4,2],[1,4],[2,5]]
        // Output: true
        int n = 5;
        List<List<Integer>> edges = new ArrayList<>(List.of(List.of(1, 2), List.of(2, 3), List.of(3, 4), List.of(4, 2), List.of(1, 4), List.of(2, 5)));
        boolean expected = true;

        boolean actual = solution.isPossible(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, edges = [[1,2],[3,4]]
        // Output: true
        int n = 4;
        List<List<Integer>> edges = new ArrayList<>(List.of(List.of(1, 2), List.of(3, 4)));
        boolean expected = true;

        boolean actual = solution.isPossible(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, edges = [[1,2],[1,3],[1,4]]
        // Output: false
        int n = 4;
        List<List<Integer>> edges = new ArrayList<>(List.of(List.of(1, 2), List.of(1, 3), List.of(1, 4)));
        boolean expected = false;

        boolean actual = solution.isPossible(n, edges);

        assertEquals(expected, actual);
    }
}
