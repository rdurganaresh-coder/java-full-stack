package leetcode.math_bits.lc_1447_simplified_fractions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1447_SimplifiedFractions}.
 * Problem: Simplified Fractions - https://leetcode.com/problems/simplified-fractions/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1447_SimplifiedFractionsTest {

    private final Solution1447_SimplifiedFractions solution = new Solution1447_SimplifiedFractions();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: ["1/2"]
        int n = 2;
        List<String> expected = List.of("1/2");

        List<String> actual = solution.simplifiedFractions(n);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3
        // Output: ["1/2","1/3","2/3"]
        int n = 3;
        List<String> expected = List.of("1/2", "1/3", "2/3");

        List<String> actual = solution.simplifiedFractions(n);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4
        // Output: ["1/2","1/3","1/4","2/3","3/4"]
        int n = 4;
        List<String> expected = List.of("1/2", "1/3", "1/4", "2/3", "3/4");

        List<String> actual = solution.simplifiedFractions(n);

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
