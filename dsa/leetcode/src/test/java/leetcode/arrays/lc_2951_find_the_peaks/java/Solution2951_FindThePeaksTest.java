package leetcode.arrays.lc_2951_find_the_peaks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2951_FindThePeaks}.
 * Problem: Find the Peaks - https://leetcode.com/problems/find-the-peaks/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2951_FindThePeaksTest {

    private final Solution2951_FindThePeaks solution = new Solution2951_FindThePeaks();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mountain = [2,4,4]
        // Output: []
        int[] mountain = new int[]{2, 4, 4};
        List<Integer> expected = List.of();

        List<Integer> actual = solution.findPeaks(mountain);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mountain = [1,4,3,8,5]
        // Output: [1,3]
        int[] mountain = new int[]{1, 4, 3, 8, 5};
        List<Integer> expected = List.of(1, 3);

        List<Integer> actual = solution.findPeaks(mountain);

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
