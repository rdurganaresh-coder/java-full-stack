package leetcode.backtracking.lc_0216_combination_sum_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0216_CombinationSumIii_Approach2}.
 * Problem: Combination Sum III - https://leetcode.com/problems/combination-sum-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0216_CombinationSumIii_Approach2Test {

    private final Solution0216_CombinationSumIii_Approach2 solution = new Solution0216_CombinationSumIii_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 3, n = 7
        // Output: [[1,2,4]]
        int k = 3;
        int n = 7;
        List<List<Integer>> expected = List.of(List.of(1, 2, 4));

        List<List<Integer>> actual = solution.combinationSum3(k, n);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 3, n = 9
        // Output: [[1,2,6],[1,3,5],[2,3,4]]
        int k = 3;
        int n = 9;
        List<List<Integer>> expected = List.of(List.of(1, 2, 6), List.of(1, 3, 5), List.of(2, 3, 4));

        List<List<Integer>> actual = solution.combinationSum3(k, n);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  k = 4, n = 1
        // Output: []
        int k = 4;
        int n = 1;
        List<List<Integer>> expected = List.of();

        List<List<Integer>> actual = solution.combinationSum3(k, n);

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
