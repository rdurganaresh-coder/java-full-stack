package leetcode.backtracking.lc_0491_non_decreasing_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0491_NonDecreasingSubsequences}.
 * Problem: Non-decreasing Subsequences - https://leetcode.com/problems/non-decreasing-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0491_NonDecreasingSubsequencesTest {

    private final Solution0491_NonDecreasingSubsequences solution = new Solution0491_NonDecreasingSubsequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,6,7,7]
        // Output: [[4,6],[4,6,7],[4,6,7,7],[4,7],[4,7,7],[6,7],[6,7,7],[7,7]]
        int[] nums = new int[]{4, 6, 7, 7};
        List<List<Integer>> expected = List.of(List.of(4, 6), List.of(4, 6, 7), List.of(4, 6, 7, 7), List.of(4, 7), List.of(4, 7, 7), List.of(6, 7), List.of(6, 7, 7), List.of(7, 7));

        List<List<Integer>> actual = solution.findSubsequences(nums);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,4,3,2,1]
        // Output: [[4,4]]
        int[] nums = new int[]{4, 4, 3, 2, 1};
        List<List<Integer>> expected = List.of(List.of(4, 4));

        List<List<Integer>> actual = solution.findSubsequences(nums);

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
