package leetcode.arrays.lc_1557_minimum_number_of_vertices_to_reach_all_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1557_MinimumNumberOfVerticesToReachAllNodes}.
 * Problem: Minimum Number of Vertices to Reach All Nodes - https://leetcode.com/problems/minimum-number-of-vertices-to-reach-all-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1557_MinimumNumberOfVerticesToReachAllNodesTest {

    private final Solution1557_MinimumNumberOfVerticesToReachAllNodes solution = new Solution1557_MinimumNumberOfVerticesToReachAllNodes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, edges = [[0,1],[0,2],[2,5],[3,4],[4,2]]
        // Output: [0,3]
        int n = 6;
        List<List<Integer>> edges = new ArrayList<>(List.of(List.of(0, 1), List.of(0, 2), List.of(2, 5), List.of(3, 4), List.of(4, 2)));
        List<Integer> expected = List.of(0, 3);

        List<Integer> actual = solution.findSmallestSetOfVertices(n, edges);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, edges = [[0,1],[2,1],[3,1],[1,4],[2,4]]
        // Output: [0,2,3]
        int n = 5;
        List<List<Integer>> edges = new ArrayList<>(List.of(List.of(0, 1), List.of(2, 1), List.of(3, 1), List.of(1, 4), List.of(2, 4)));
        List<Integer> expected = List.of(0, 2, 3);

        List<Integer> actual = solution.findSmallestSetOfVertices(n, edges);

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
