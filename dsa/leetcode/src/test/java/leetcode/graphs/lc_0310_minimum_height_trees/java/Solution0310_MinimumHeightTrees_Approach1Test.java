package leetcode.graphs.lc_0310_minimum_height_trees.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0310_MinimumHeightTrees_Approach1}.
 * Problem: Minimum Height Trees - https://leetcode.com/problems/minimum-height-trees/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0310_MinimumHeightTrees_Approach1Test {

    private final Solution0310_MinimumHeightTrees_Approach1 solution = new Solution0310_MinimumHeightTrees_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, edges = [[1,0],[1,2],[1,3]]
        // Output: [1]
        int n = 4;
        int[][] edges = new int[][]{{1, 0}, {1, 2}, {1, 3}};
        List<Integer> expected = List.of(1);

        List<Integer> actual = solution.findMinHeightTrees(n, edges);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, edges = [[3,0],[3,1],[3,2],[3,4],[5,4]]
        // Output: [3,4]
        int n = 6;
        int[][] edges = new int[][]{{3, 0}, {3, 1}, {3, 2}, {3, 4}, {5, 4}};
        List<Integer> expected = List.of(3, 4);

        List<Integer> actual = solution.findMinHeightTrees(n, edges);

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
