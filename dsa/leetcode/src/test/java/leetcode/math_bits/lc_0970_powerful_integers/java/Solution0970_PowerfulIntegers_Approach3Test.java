package leetcode.math_bits.lc_0970_powerful_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0970_PowerfulIntegers_Approach3}.
 * Problem: Powerful Integers - https://leetcode.com/problems/powerful-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0970_PowerfulIntegers_Approach3Test {

    private final Solution0970_PowerfulIntegers_Approach3 solution = new Solution0970_PowerfulIntegers_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 2, y = 3, bound = 10
        // Output: [2,3,4,5,7,9,10]
        int x = 2;
        int y = 3;
        int bound = 10;
        List<Integer> expected = List.of(2, 3, 4, 5, 7, 9, 10);

        List<Integer> actual = solution.powerfulIntegers(x, y, bound);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 3, y = 5, bound = 15
        // Output: [2,4,6,8,10,14]
        int x = 3;
        int y = 5;
        int bound = 15;
        List<Integer> expected = List.of(2, 4, 6, 8, 10, 14);

        List<Integer> actual = solution.powerfulIntegers(x, y, bound);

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
