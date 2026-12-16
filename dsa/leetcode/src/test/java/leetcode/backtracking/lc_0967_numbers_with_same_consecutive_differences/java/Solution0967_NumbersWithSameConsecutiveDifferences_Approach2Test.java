package leetcode.backtracking.lc_0967_numbers_with_same_consecutive_differences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0967_NumbersWithSameConsecutiveDifferences_Approach2}.
 * Problem: Numbers With Same Consecutive Differences - https://leetcode.com/problems/numbers-with-same-consecutive-differences/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0967_NumbersWithSameConsecutiveDifferences_Approach2Test {

    private final Solution0967_NumbersWithSameConsecutiveDifferences_Approach2 solution = new Solution0967_NumbersWithSameConsecutiveDifferences_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 7
        // Output: [181,292,707,818,929]
        int N = 3;
        int K = 7;
        int[] expected = new int[]{181, 292, 707, 818, 929};

        int[] actual = solution.numsSameConsecDiff(N, K);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, k = 1
        // Output: [10,12,21,23,32,34,43,45,54,56,65,67,76,78,87,89,98]
        int N = 2;
        int K = 1;
        int[] expected = new int[]{10, 12, 21, 23, 32, 34, 43, 45, 54, 56, 65, 67, 76, 78, 87, 89, 98};

        int[] actual = solution.numsSameConsecDiff(N, K);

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
