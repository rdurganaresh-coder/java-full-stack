package leetcode.math_bits.lc_2961_double_modular_exponentiation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2961_DoubleModularExponentiation}.
 * Problem: Double Modular Exponentiation - https://leetcode.com/problems/double-modular-exponentiation/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2961_DoubleModularExponentiationTest {

    private final Solution2961_DoubleModularExponentiation solution = new Solution2961_DoubleModularExponentiation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  variables = [[2,3,3,10],[3,3,3,1],[6,1,1,4]], target = 2
        // Output: [0,2]
        int[][] variables = new int[][]{{2, 3, 3, 10}, {3, 3, 3, 1}, {6, 1, 1, 4}};
        int target = 2;
        List<Integer> expected = List.of(0, 2);

        List<Integer> actual = solution.getGoodIndices(variables, target);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  variables = [[39,3,1000,1000]], target = 17
        // Output: []
        int[][] variables = new int[][]{{39, 3, 1000, 1000}};
        int target = 17;
        List<Integer> expected = List.of();

        List<Integer> actual = solution.getGoodIndices(variables, target);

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
