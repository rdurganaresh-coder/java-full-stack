package leetcode.arrays.lc_2155_all_divisions_with_the_highest_score_of_a_binary_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1}.
 * Problem: All Divisions With the Highest Score of a Binary Array - https://leetcode.com/problems/all-divisions-with-the-highest-score-of-a-binary-array/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1Test {

    private final Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1 solution = new Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,0,1,0]
        // Output: [2,4]
        int[] nums = new int[]{0, 0, 1, 0};
        List<Integer> expected = List.of(2, 4);

        List<Integer> actual = solution.maxScoreIndices(nums);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,0,0]
        // Output: [3]
        int[] nums = new int[]{0, 0, 0};
        List<Integer> expected = List.of(3);

        List<Integer> actual = solution.maxScoreIndices(nums);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1]
        // Output: [0]
        int[] nums = new int[]{1, 1};
        List<Integer> expected = List.of(0);

        List<Integer> actual = solution.maxScoreIndices(nums);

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
