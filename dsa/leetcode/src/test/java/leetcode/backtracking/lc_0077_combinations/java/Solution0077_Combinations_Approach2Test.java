package leetcode.backtracking.lc_0077_combinations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0077_Combinations_Approach2}.
 * Problem: Combinations - https://leetcode.com/problems/combinations/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0077_Combinations_Approach2Test {

    private final Solution0077_Combinations_Approach2 solution = new Solution0077_Combinations_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, k = 2
        // Output: [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
        int n = 4;
        int k = 2;
        List<List<Integer>> expected = List.of(List.of(1, 2), List.of(1, 3), List.of(1, 4), List.of(2, 3), List.of(2, 4), List.of(3, 4));

        List<List<Integer>> actual = solution.combine(n, k);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, k = 1
        // Output: [[1]]
        int n = 1;
        int k = 1;
        List<List<Integer>> expected = List.of(List.of(1));

        List<List<Integer>> actual = solution.combine(n, k);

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
