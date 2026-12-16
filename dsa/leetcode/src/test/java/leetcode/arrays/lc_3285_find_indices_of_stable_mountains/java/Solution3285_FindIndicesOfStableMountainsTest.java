package leetcode.arrays.lc_3285_find_indices_of_stable_mountains.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3285_FindIndicesOfStableMountains}.
 * Problem: Find Indices of Stable Mountains - https://leetcode.com/problems/find-indices-of-stable-mountains/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution3285_FindIndicesOfStableMountainsTest {

    private final Solution3285_FindIndicesOfStableMountains solution = new Solution3285_FindIndicesOfStableMountains();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  height = [1,2,3,4,5], threshold = 2
        // Output: [3,4]
        int[] height = new int[]{1, 2, 3, 4, 5};
        int threshold = 2;
        List<Integer> expected = List.of(3, 4);

        List<Integer> actual = solution.stableMountains(height, threshold);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  height = [10,1,10,1,10], threshold = 3
        // Output: [1,3]
        int[] height = new int[]{10, 1, 10, 1, 10};
        int threshold = 3;
        List<Integer> expected = List.of(1, 3);

        List<Integer> actual = solution.stableMountains(height, threshold);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  height = [10,1,10,1,10], threshold = 10
        // Output: []
        int[] height = new int[]{10, 1, 10, 1, 10};
        int threshold = 10;
        List<Integer> expected = List.of();

        List<Integer> actual = solution.stableMountains(height, threshold);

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
