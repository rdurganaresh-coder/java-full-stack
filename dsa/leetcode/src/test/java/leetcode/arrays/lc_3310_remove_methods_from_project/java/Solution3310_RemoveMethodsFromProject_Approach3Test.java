package leetcode.arrays.lc_3310_remove_methods_from_project.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3310_RemoveMethodsFromProject_Approach3}.
 * Problem: Remove Methods From Project - https://leetcode.com/problems/remove-methods-from-project/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution3310_RemoveMethodsFromProject_Approach3Test {

    private final Solution3310_RemoveMethodsFromProject_Approach3 solution = new Solution3310_RemoveMethodsFromProject_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, k = 1, invocations = [[1,2],[0,1],[3,2]]
        // Output: [0,1,2,3]
        int n = 4;
        int k = 1;
        int[][] invocations = new int[][]{{1, 2}, {0, 1}, {3, 2}};
        List<Integer> expected = List.of(0, 1, 2, 3);

        List<Integer> actual = solution.remainingMethods(n, k, invocations);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, k = 0, invocations = [[1,2],[0,2],[0,1],[3,4]]
        // Output: [3,4]
        int n = 5;
        int k = 0;
        int[][] invocations = new int[][]{{1, 2}, {0, 2}, {0, 1}, {3, 4}};
        List<Integer> expected = List.of(3, 4);

        List<Integer> actual = solution.remainingMethods(n, k, invocations);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, k = 2, invocations = [[1,2],[0,1],[2,0]]
        // Output: []
        int n = 3;
        int k = 2;
        int[][] invocations = new int[][]{{1, 2}, {0, 1}, {2, 0}};
        List<Integer> expected = List.of();

        List<Integer> actual = solution.remainingMethods(n, k, invocations);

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
