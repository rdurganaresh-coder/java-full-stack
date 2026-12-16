package leetcode.backtracking.lc_2178_maximum_split_of_positive_even_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2178_MaximumSplitOfPositiveEvenIntegers}.
 * Problem: Maximum Split of Positive Even Integers - https://leetcode.com/problems/maximum-split-of-positive-even-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2178_MaximumSplitOfPositiveEvenIntegersTest {

    private final Solution2178_MaximumSplitOfPositiveEvenIntegers solution = new Solution2178_MaximumSplitOfPositiveEvenIntegers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  finalSum = 12
        // Output: [2,4,6]
        long finalSum = 12L;
        List<Long> expected = List.of(2L, 4L, 6L);

        List<Long> actual = solution.maximumEvenSplit(finalSum);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  finalSum = 7
        // Output: []
        long finalSum = 7L;
        List<Long> expected = List.of();

        List<Long> actual = solution.maximumEvenSplit(finalSum);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  finalSum = 28
        // Output: [6,8,2,12]
        long finalSum = 28L;
        List<Long> expected = List.of(6L, 8L, 2L, 12L);

        List<Long> actual = solution.maximumEvenSplit(finalSum);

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
