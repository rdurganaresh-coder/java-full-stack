package leetcode.backtracking.lc_0816_ambiguous_coordinates.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0816_AmbiguousCoordinates_Approach1}.
 * Problem: Ambiguous Coordinates - https://leetcode.com/problems/ambiguous-coordinates/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0816_AmbiguousCoordinates_Approach1Test {

    private final Solution0816_AmbiguousCoordinates_Approach1 solution = new Solution0816_AmbiguousCoordinates_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "(123)"
        // Output: ["(1, 2.3)","(1, 23)","(1.2, 3)","(12, 3)"]
        String s = "(123)";
        List<String> expected = List.of("(1, 2.3)", "(1, 23)", "(1.2, 3)", "(12, 3)");

        List<String> actual = solution.ambiguousCoordinates(s);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "(0123)"
        // Output: ["(0, 1.23)","(0, 12.3)","(0, 123)","(0.1, 2.3)","(0.1, 23)","(0.12, 3)"]
        String s = "(0123)";
        List<String> expected = List.of("(0, 1.23)", "(0, 12.3)", "(0, 123)", "(0.1, 2.3)", "(0.1, 23)", "(0.12, 3)");

        List<String> actual = solution.ambiguousCoordinates(s);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "(00011)"
        // Output: ["(0, 0.011)","(0.001, 1)"]
        String s = "(00011)";
        List<String> expected = List.of("(0, 0.011)", "(0.001, 1)");

        List<String> actual = solution.ambiguousCoordinates(s);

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
