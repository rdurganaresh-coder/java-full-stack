package leetcode.math_bits.lc_1362_closest_divisors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1362_ClosestDivisors_Approach3}.
 * Problem: Closest Divisors - https://leetcode.com/problems/closest-divisors/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1362_ClosestDivisors_Approach3Test {

    private final Solution1362_ClosestDivisors_Approach3 solution = new Solution1362_ClosestDivisors_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 8
        // Output: [3,3]
        int num = 8;
        int[] expected = new int[]{3, 3};

        int[] actual = solution.closestDivisors(num);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 123
        // Output: [5,25]
        int num = 123;
        int[] expected = new int[]{5, 25};

        int[] actual = solution.closestDivisors(num);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = 999
        // Output: [40,25]
        int num = 999;
        int[] expected = new int[]{40, 25};

        int[] actual = solution.closestDivisors(num);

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
