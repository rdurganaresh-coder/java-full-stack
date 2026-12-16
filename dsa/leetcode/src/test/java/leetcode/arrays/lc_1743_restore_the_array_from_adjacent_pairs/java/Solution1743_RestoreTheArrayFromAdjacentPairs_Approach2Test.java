package leetcode.arrays.lc_1743_restore_the_array_from_adjacent_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2}.
 * Problem: Restore the Array From Adjacent Pairs - https://leetcode.com/problems/restore-the-array-from-adjacent-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2Test {

    private final Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2 solution = new Solution1743_RestoreTheArrayFromAdjacentPairs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  adjacentPairs = [[2,1],[3,4],[3,2]]
        // Output: [1,2,3,4]
        int[][] adjacentPairs = new int[][]{{2, 1}, {3, 4}, {3, 2}};
        int[] expected = new int[]{1, 2, 3, 4};

        int[] actual = solution.restoreArray(adjacentPairs);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  adjacentPairs = [[4,-2],[1,4],[-3,1]]
        // Output: [-2,4,1,-3]
        int[][] adjacentPairs = new int[][]{{4, -2}, {1, 4}, {-3, 1}};
        int[] expected = new int[]{-2, 4, 1, -3};

        int[] actual = solution.restoreArray(adjacentPairs);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  adjacentPairs = [[100000,-100000]]
        // Output: [100000,-100000]
        int[][] adjacentPairs = new int[][]{{100000, -100000}};
        int[] expected = new int[]{100000, -100000};

        int[] actual = solution.restoreArray(adjacentPairs);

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
