package leetcode.graphs.lc_2699_modify_graph_edge_weights.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2699_ModifyGraphEdgeWeights_Approach1}.
 * Problem: Modify Graph Edge Weights - https://leetcode.com/problems/modify-graph-edge-weights/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2699_ModifyGraphEdgeWeights_Approach1Test {

    private final Solution2699_ModifyGraphEdgeWeights_Approach1 solution = new Solution2699_ModifyGraphEdgeWeights_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, edges = [[4,1,-1],[2,0,-1],[0,3,-1],[4,3,-1]], source = 0, destination = 1, target = 5
        // Output: [[4,1,1],[2,0,1],[0,3,3],[4,3,1]]
        int n = 5;
        int[][] edges = new int[][]{{4, 1, -1}, {2, 0, -1}, {0, 3, -1}, {4, 3, -1}};
        int source = 0;
        int destination = 1;
        int target = 5;
        int[][] expected = new int[][]{{4, 1, 1}, {2, 0, 1}, {0, 3, 3}, {4, 3, 1}};

        int[][] actual = solution.modifiedGraphEdges(n, edges, source, destination, target);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[0,1,-1],[0,2,5]], source = 0, destination = 2, target = 6
        // Output: []
        int n = 3;
        int[][] edges = new int[][]{{0, 1, -1}, {0, 2, 5}};
        int source = 0;
        int destination = 2;
        int target = 6;
        int[][] expected = new int[][]{};

        int[][] actual = solution.modifiedGraphEdges(n, edges, source, destination, target);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, edges = [[1,0,4],[1,2,3],[2,3,5],[0,3,-1]], source = 0, destination = 2, target = 6
        // Output: [[1,0,4],[1,2,3],[2,3,5],[0,3,1]]
        int n = 4;
        int[][] edges = new int[][]{{1, 0, 4}, {1, 2, 3}, {2, 3, 5}, {0, 3, -1}};
        int source = 0;
        int destination = 2;
        int target = 6;
        int[][] expected = new int[][]{{1, 0, 4}, {1, 2, 3}, {2, 3, 5}, {0, 3, 1}};

        int[][] actual = solution.modifiedGraphEdges(n, edges, source, destination, target);

        assertSameElements(expected, actual);
    }

    // ---- helper: "any order" answers. Top-level order is always ignored; if the strict check fails, inner order is ignored too ----
    private static void assertSameElements(Object expected, Object actual) {
        if (canonicalSorted(expected, false).equals(canonicalSorted(actual, false))) return;
        assertEquals(canonicalSorted(expected, true), canonicalSorted(actual, true));
    }

    private static List<String> canonicalSorted(Object container, boolean sortInner) {
        List<String> out = children(container, sortInner);
        Collections.sort(out);
        return out;
    }

    private static List<String> children(Object container, boolean sortInner) {
        List<String> out = new ArrayList<>();
        if (container instanceof Collection) {
            for (Object e : (Collection<?>) container) out.add(canonical(e, sortInner));
        } else if (container != null && container.getClass().isArray()) {
            for (int i = 0; i < Array.getLength(container); i++) out.add(canonical(Array.get(container, i), sortInner));
        }
        return out;
    }

    private static String canonical(Object e, boolean sortInner) {
        if (e instanceof Collection || (e != null && e.getClass().isArray())) {
            List<String> parts = children(e, sortInner);
            if (sortInner) Collections.sort(parts);
            return parts.toString();
        }
        return String.valueOf(e);
    }
}
