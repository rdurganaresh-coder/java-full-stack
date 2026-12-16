package leetcode.graphs.lc_1489_find_critical_and_pseudo_critical_edges_in_minimum_spanning_tr.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree}.
 * Problem: Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree - https://leetcode.com/problems/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTreeTest {

    private final Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree solution = new Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, edges = [[0,1,1],[1,2,1],[2,3,2],[0,3,2],[0,4,3],[3,4,3],[1,4,6]]
        // Output: [[0,1],[2,3,4,5]]
        int n = 5;
        int[][] edges = new int[][]{{0, 1, 1}, {1, 2, 1}, {2, 3, 2}, {0, 3, 2}, {0, 4, 3}, {3, 4, 3}, {1, 4, 6}};
        List<List<Integer>> expected = List.of(List.of(0, 1), List.of(2, 3, 4, 5));

        List<List<Integer>> actual = solution.findCriticalAndPseudoCriticalEdges(n, edges);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, edges = [[0,1,1],[1,2,1],[2,3,1],[0,3,1]]
        // Output: [[],[0,1,2,3]]
        int n = 4;
        int[][] edges = new int[][]{{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {0, 3, 1}};
        List<List<Integer>> expected = List.of(List.of(), List.of(0, 1, 2, 3));

        List<List<Integer>> actual = solution.findCriticalAndPseudoCriticalEdges(n, edges);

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
