package leetcode.backtracking.lc_0039_combination_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0039_CombinationSum_Approach2}.
 * Problem: Combination Sum - https://leetcode.com/problems/combination-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0039_CombinationSum_Approach2Test {

    private final Solution0039_CombinationSum_Approach2 solution = new Solution0039_CombinationSum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  candidates = [2,3,6,7], target = 7
        // Output: [[2,2,3],[7]]
        int[] candidates = new int[]{2, 3, 6, 7};
        int target = 7;
        List<List<Integer>> expected = List.of(List.of(2, 2, 3), List.of(7));

        List<List<Integer>> actual = solution.combinationSum(candidates, target);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  candidates = [2,3,5], target = 8
        // Output: [[2,2,2,2],[2,3,3],[3,5]]
        int[] candidates = new int[]{2, 3, 5};
        int target = 8;
        List<List<Integer>> expected = List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5));

        List<List<Integer>> actual = solution.combinationSum(candidates, target);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  candidates = [2], target = 1
        // Output: []
        int[] candidates = new int[]{2};
        int target = 1;
        List<List<Integer>> expected = List.of();

        List<List<Integer>> actual = solution.combinationSum(candidates, target);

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
